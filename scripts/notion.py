"""이번 푸시에 올라온 풀이를 노션 TIL 데이터베이스에 정리한다.

사용법: NOTION_TOKEN=... NOTION_DATABASE_ID=... python3 scripts/notion.py <이전 커밋> <현재 커밋> <GitHub blob 주소>
"""
import json
import os
import sys
import urllib.error
import urllib.request
from urllib.parse import quote

from til import parse_readme, solutions


def request(method, path, body=None):
    call = urllib.request.Request(
        f"https://api.notion.com/v1/{path}", method=method,
        data=None if body is None else json.dumps(body).encode(),
        headers={
            "Authorization": f"Bearer {os.environ['NOTION_TOKEN']}",
            "Notion-Version": "2026-12-01",
            "Content-Type": "application/json",
        },
    )
    try:
        with urllib.request.urlopen(call, timeout=30) as response:
            return json.load(response)
    except urllib.error.HTTPError as error:
        raise RuntimeError(f"노션 {method} {path} 실패 ({error.code}): {error.read().decode()}") from error


def block(kind, text="", link=None):
    content = {"content": text}
    if link:
        content["link"] = {"url": link}
    return {"type": kind, kind: {"rich_text": [{"type": "text", "text": content}] if text else []}}


def plain(item):
    return "".join(part["plain_text"] for part in item[item["type"]].get("rich_text", []))


def solution_blocks(level, language, category, code_url):
    return [
        block("heading_3", "풀이"),
        block("bulleted_list_item", ", ".join(filter(None, (level, language, category)))),
        block("bulleted_list_item", "GitHub 코드", code_url),
    ]


def sync(source, readme, language, learned, blob_url, send=request):
    day, link, title, level, category = parse_readme(readme)
    solution = solution_blocks(level, language, category, f"{blob_url}/{quote(source.as_posix())}")
    data_source = send("GET", f"databases/{os.environ['NOTION_DATABASE_ID']}")["data_sources"][0]["id"]
    # 직접 쓴 글의 링크에는 www가 붙을 수 있어 주소 끝부분으로 찾는다.
    found = send("POST", f"data_sources/{data_source}/query", {
        "filter": {"property": "링크", "url": {"ends_with": link.split("//")[-1]}},
    })["results"]
    if not found:
        send("POST", "pages", {
            "parent": {"type": "data_source_id", "data_source_id": data_source},
            "properties": {
                "이름": {"title": [{"text": {"content": title}}]},
                "날짜": {"date": {"start": day}},
                "분류": {"select": {"name": "코딩테스트"}},
                "링크": {"url": link},
            },
            "children": [
                block("heading_3", "배운 것"), block("paragraph", learned),
                block("heading_3", "헷갈린 점"), block("paragraph"),
                block("heading_3", "다음에 할 것"), block("paragraph"),
                *solution,
            ],
        })
        return

    # 이미 있는 글은 지우거나 고치지 않고 빠진 것만 더한다.
    children = f"blocks/{found[0]['id']}/children"
    # shortcut: 앞의 블록 100개만 읽는다, 글 하나가 그보다 길어지면 페이지를 넘겨 읽는다.
    blocks = send("GET", f"{children}?page_size=100")["results"]
    texts = [plain(item) for item in blocks]
    if learned and not any(learned in text for text in texts):
        body = {"children": [block("paragraph", learned)]}
        if "배운 것" in texts:
            heading = blocks[texts.index("배운 것")]["id"]
            body["position"] = {"type": "after_block", "after_block": {"id": heading}}
        send("PATCH", children, body)
    if "풀이" not in texts:
        send("PATCH", children, {"children": solution})


if __name__ == "__main__":
    for solution in solutions(sys.argv[1], sys.argv[2]):
        sync(*solution, sys.argv[3])

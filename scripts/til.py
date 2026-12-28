"""이번 푸시에 올라온 풀이를 TIL 파일에 추가한다. 'TIL:' 주석은 '배운 것'에 적는다.

사용법: python3 scripts/til.py <이전 커밋> <현재 커밋> <TIL 폴더>
"""
import re
import subprocess
import sys
from pathlib import Path

TIL_LINE = re.compile(r"^[ \t]*(?://+|#|--|/?\*+)[ \t]*TIL[ \t]*:[ \t]*(.*?)[ \t]*(?:\*/)?[ \t\r]*$", re.MULTILINE)
LANGUAGES = {".java": "Java", ".cpp": "C++", ".kt": "Kotlin", ".py": "Python", ".sql": "SQL"}


def find(pattern, text):
    match = re.search(pattern, text, re.MULTILINE)
    return match.groups() if match else None


def parse_readme(readme):
    """(날짜, 문제 링크, 제목, 난이도, 분류)"""
    title = find(r"^# \[(.+?)\] (.+) - \d+\s*$", readme)
    link = find(r"^\[문제 링크\]\((.+?)\)", readme)
    day = find(r"^### 제출 일자\s+(\d+)년 (\d+)월 (\d+)일", readme)
    if not (title and link and day):
        raise ValueError("백준허브 README 형식이 바뀌어 제목, 링크, 제출 일자를 찾지 못했습니다")
    category = find(r"^### (?:분류|구분)\s+(.+)$", readme)
    year, month, date = map(int, day)
    return (
        f"{year}-{month:02}-{date:02}", link[0], title[1], title[0],
        category[0].split(">")[-1].strip() if category else "",
    )


def make_entry(readme, language, learned):
    """(날짜, 문제 링크, TIL 항목)"""
    day, link, title, level, category = parse_readme(readme)
    details = [f"[문제 링크]({link})", language]
    if category:
        details.append(category)
    entry = (
        f"## 🧩 {title} ({level})\n\n"
        f"- **한 일**: {', '.join(details)}\n"
        f"- **배운 것**: {learned}".rstrip() + "\n"
        "- **막힌 점, 다음에 할 것**:\n"
    )
    return day, link, entry


def add_entry(folder, day, link, entry, learned):
    path = folder / f"{day}.md"
    text = path.read_text(encoding="utf-8") if path.exists() else f"# {day}\n"
    if f"]({link})" in text:  # 같은 문제를 두 번 적지 않고, 비어 있는 '배운 것'만 채운다.
        empty = rf"(\]\({re.escape(link)}\).*\n- \*\*배운 것\*\*:)[ \t]*$"
        path.write_text(re.sub(empty, lambda m: f"{m[1]} {learned}".rstrip(), text, flags=re.MULTILINE), encoding="utf-8")
        return
    folder.mkdir(parents=True, exist_ok=True)
    path.write_text(f"{text.rstrip()}\n\n{entry}", encoding="utf-8")


def solutions(before, after):
    """이번 푸시에 바뀐 풀이마다 (경로, README, 언어, 배운 것)"""
    changed = subprocess.run(
        ["git", "diff", "--name-only", "--diff-filter=AM", "-z", before, after],
        check=True, capture_output=True, encoding="utf-8",
    ).stdout.split("\0")
    for name in filter(None, changed):
        source = Path(name)
        readme = source.parent / "README.md"
        if source.parts[0] not in ("백준", "프로그래머스") or source.suffix == ".md" or not readme.exists():
            continue
        learned = " / ".join(filter(None, TIL_LINE.findall(source.read_text(encoding="utf-8"))))
        language = LANGUAGES.get(source.suffix, source.suffix.lstrip("."))
        yield source, readme.read_text(encoding="utf-8"), language, learned


def main(before, after, folder):
    for _, readme, language, learned in solutions(before, after):
        add_entry(folder, *make_entry(readme, language, learned), learned)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2], Path(sys.argv[3]))

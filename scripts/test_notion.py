import os
import unittest
from pathlib import Path
from unittest.mock import patch

from notion import plain, sync
from test_til import BAEKJOON

SOURCE = Path("백준/Silver/11652. 카드/카드.java")


class FakeNotion:
    """페이지 하나를 기억하는 가짜 노션"""

    def __init__(self, blocks=None):
        self.blocks = blocks
        self.page = None
        self.filter = None

    def add(self, items, index):
        for item in items:
            item["id"] = f"b{id(item)}"
            for part in item[item["type"]]["rich_text"]:
                part["plain_text"] = part["text"]["content"]
        self.blocks[index:index] = items

    def __call__(self, method, path, body=None):
        if path.startswith("databases/"):
            return {"data_sources": [{"id": "ds"}]}
        if path == "data_sources/ds/query":
            self.filter = body["filter"]
            return {"results": [] if self.blocks is None else [{"id": "page"}]}
        if path == "pages":
            self.page, self.blocks = body, []
            self.add(body["children"], 0)
        elif method == "PATCH":
            index = len(self.blocks)
            if "position" in body:
                target = body["position"]["after_block"]["id"]
                index = [item["id"] for item in self.blocks].index(target) + 1
            self.add(body["children"], index)
        return {"results": self.blocks}

    def texts(self):
        return [plain(item) for item in self.blocks]


@patch.dict(os.environ, {"NOTION_DATABASE_ID": "db"})
class NotionTest(unittest.TestCase):
    def run_sync(self, notion, learned=""):
        sync(SOURCE, BAEKJOON, "Java", learned, "https://github.com/me/repo/blob/master", notion)

    def test_creates_page(self):
        notion = FakeNotion()
        self.run_sync(notion, "배움")
        properties = notion.page["properties"]
        self.assertEqual(properties["이름"]["title"][0]["text"]["content"], "카드")
        self.assertEqual(properties["날짜"]["date"]["start"], "2026-01-02")
        self.assertEqual(properties["링크"]["url"], "https://acmicpc.net/problem/11652")
        self.assertEqual(notion.filter["url"], {"ends_with": "acmicpc.net/problem/11652"})
        self.assertEqual(notion.texts(), [
            "배운 것", "배움", "헷갈린 점", "", "다음에 할 것", "",
            "풀이", "Silver IV, Java, 자료 구조, 정렬", "GitHub 코드",
        ])
        url = notion.blocks[-1]["bulleted_list_item"]["rich_text"][0]["text"]["link"]["url"]
        self.assertTrue(url.startswith("https://github.com/me/repo/blob/master/%EB%B0%B1"))
        self.assertNotIn(" ", url)

    def test_comment_added_later_goes_under_heading_once(self):
        notion = FakeNotion()
        self.run_sync(notion)
        for _ in range(2):
            self.run_sync(notion, "나중에 배움")
        self.assertEqual(notion.texts()[:3], ["배운 것", "나중에 배움", ""])
        self.assertEqual(notion.texts().count("나중에 배움"), 1)
        self.assertEqual(notion.texts().count("풀이"), 1)

    def test_keeps_handwritten_page(self):
        notion = FakeNotion([])
        notion.add([{"type": "paragraph", "paragraph": {"rich_text": [{"text": {"content": "직접 쓴 글"}}]}}], 0)
        self.run_sync(notion, "배움")
        self.assertIsNone(notion.page)
        self.assertEqual(notion.texts()[:3], ["직접 쓴 글", "배움", "풀이"])


if __name__ == "__main__":
    unittest.main()

import tempfile
import unittest
from pathlib import Path

from til import TIL_LINE, add_entry, make_entry

BAEKJOON = """# [Silver IV] 카드 - 11652 

[문제 링크](https://acmicpc.net/problem/11652) 

### 분류

자료 구조, 정렬

### 제출 일자

2026년 1월 2일 22:33:42

### 문제 설명

<p>옮기면 안 되는 본문</p>
"""


class TilTest(unittest.TestCase):
    def test_til_line(self):
        for line in ("// TIL: 배움", "# TIL: 배움", "/* TIL: 배움 */", " * TIL : 배움", "-- TIL: 배움"):
            self.assertEqual(TIL_LINE.findall(f"code\n{line}\ncode"), ["배움"], line)
        self.assertEqual(TIL_LINE.findall('print("TIL: 아님")\nint UTIL;'), [])
        self.assertEqual(TIL_LINE.findall("// TIL:\nint a;"), [""])

    def test_baekjoon(self):
        day, link, entry = make_entry(BAEKJOON, "Java", "배움")
        self.assertEqual((day, link), ("2026-01-02", "https://acmicpc.net/problem/11652"))
        self.assertIn("## 🧩 카드 (Silver IV)", entry)
        self.assertIn("Java, 자료 구조, 정렬\n- **배운 것**: 배움", entry)
        self.assertNotIn("본문", entry)

    def test_programmers(self):
        readme = BAEKJOON.replace("분류", "구분").replace("자료 구조, 정렬", "코딩테스트 연습 > 완전탐색")
        self.assertIn("Java, 완전탐색\n", make_entry(readme, "Java", "배움")[2])

    def test_unknown_format_fails(self):
        with self.assertRaises(ValueError):
            make_entry("# 다른 형식", "Java", "배움")

    def test_add_entry_keeps_existing_and_skips_duplicate(self):
        with tempfile.TemporaryDirectory() as directory:
            folder = Path(directory)
            path = folder / "2026-01-02.md"
            path.write_text("# 2026-01-02\n\n직접 쓴 글", encoding="utf-8")
            for _ in range(2):
                add_entry(folder, "2026-01-02", "link", "[문제 링크](link)\n")
            self.assertEqual(path.read_text(encoding="utf-8"), "# 2026-01-02\n\n직접 쓴 글\n\n[문제 링크](link)\n")


if __name__ == "__main__":
    unittest.main()

"""Rebuild the problems table in README.md from the folders inside leetcode/.

Folder convention (same as LeetHub): leetcode/<number>-<leetcode-slug>/<solution file>
Example: leetcode/0001-two-sum/two-sum.py
"""
import re
import subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LC_DIR = ROOT / "leetcode"
README = ROOT / "README.md"
START, END = "<!-- PROBLEMS:START -->", "<!-- PROBLEMS:END -->"
FOLDER_RE = re.compile(r"^(\d+)-([a-z0-9-]+)$")


def added_date(path: Path) -> str:
    out = subprocess.run(
        ["git", "log", "--diff-filter=A", "--format=%as", "--", str(path)],
        cwd=ROOT, capture_output=True, text=True,
    ).stdout.split()
    return out[-1] if out else "-"


def main() -> None:
    rows = []
    for d in LC_DIR.iterdir():
        m = FOLDER_RE.match(d.name)
        if not (d.is_dir() and m):
            continue
        num, slug = int(m.group(1)), m.group(2)
        title = slug.replace("-", " ").title()
        sol = sorted(f for f in d.iterdir() if f.is_file() and f.name.lower() != "readme.md")
        sol_link = f"[{sol[0].name}](leetcode/{d.name}/{sol[0].name})" if sol else "-"
        rows.append((num, title, slug, sol_link, added_date(d)))

    rows.sort(key=lambda r: r[0])
    lines = [
        f"**Total solved: {len(rows)}**",
        "",
        "| # | Problem | Solution | Date |",
        "|---|---------|----------|------|",
    ]
    for num, title, slug, sol_link, date in rows:
        lines.append(f"| {num} | [{title}](https://leetcode.com/problems/{slug}/) | {sol_link} | {date} |")
    block = f"{START}\n" + "\n".join(lines) + f"\n{END}"

    text = README.read_text(encoding="utf-8")
    new = re.sub(re.escape(START) + r".*?" + re.escape(END), lambda _: block, text, flags=re.S)
    if new != text:
        README.write_text(new, encoding="utf-8")
        print("README updated")
    else:
        print("README unchanged")


if __name__ == "__main__":
    main()

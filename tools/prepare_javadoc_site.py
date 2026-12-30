#!/usr/bin/env python3
"""Inject GA4 and canonical links into generated Javadoc HTML and emit sitemap.xml.

Usage:
    python3 tools/prepare_javadoc_site.py
    python3 tools/prepare_javadoc_site.py --docs-dir target/reports/apidocs
"""

from __future__ import annotations

import argparse
import html
import re
import subprocess
import xml.etree.ElementTree as ET
from pathlib import Path
from urllib.parse import quote

BASE_URL = "https://bramp.net/ffmpeg-cli-wrapper"
DOCS_DIR = Path("target/reports/apidocs")
SITEMAP_NS = "http://www.sitemaps.org/schemas/sitemap/0.9"
W3C_DATETIME_RE = re.compile(
    r"^\d{4}-\d{2}-\d{2}(T\d{2}:\d{2}(:\d{2}(\.\d+)?)?(Z|[+-]\d{2}:\d{2}))?$"
)

EXCLUDED_TOP_DIRS = {
    "src-html",
    "index-files",
    "script-dir",
    "resources",
    "jquery",
    "legal",
}
EXCLUDED_PATH_PARTS = {"class-use", "doc-files"}
EXCLUDED_FILENAMES = {
    "package-tree.html",
    "package-use.html",
    "package-frame.html",
}

GA4_SNIPPET = """<!-- Google tag (gtag.js) -->
<script async src="https://www.googletagmanager.com/gtag/js?id=G-8L223FGX0D"></script>
<script>
  window.dataLayer = window.dataLayer || [];
  function gtag() { dataLayer.push(arguments); }
  gtag('js', new Date());
  gtag('config', 'G-8L223FGX0D', { content_group: 'ffmpeg-cli-wrapper' });
</script>"""


def page_url(rel: Path, base_url: str = BASE_URL) -> str:
    """Return the canonical public URL for a Javadoc HTML path relative to docs_dir."""
    base = base_url.rstrip("/")
    if rel.as_posix() == "index.html":
        return f"{base}/"
    return f"{base}/{quote(rel.as_posix(), safe='/-._~')}"


def is_sitemap_page(rel: Path) -> bool:
    """Return True if a Javadoc HTML file should be included in sitemap.xml."""
    if len(rel.parts) == 1:
        return rel.name == "index.html"
    if rel.parts[0] in EXCLUDED_TOP_DIRS:
        return False
    if any(part in EXCLUDED_PATH_PARTS for part in rel.parts):
        return False
    if rel.name in EXCLUDED_FILENAMES or rel.name.endswith("-use.html"):
        return False
    return True


def _validate_lastmod(lastmod: str) -> str:
    value = lastmod.strip()
    if not W3C_DATETIME_RE.match(value):
        raise SystemExit(f"Invalid W3C Datetime for lastmod: {lastmod!r}")
    return value


def get_git_lastmod() -> str:
    """Return the current HEAD commit date in validated W3C Datetime format."""
    lastmod = subprocess.check_output(
        ["git", "log", "-1", "--format=%cI"],
        text=True,
    ).strip()
    return _validate_lastmod(lastmod)


def prepare_javadoc_site(
    docs_dir: Path,
    base_url: str = BASE_URL,
    lastmod: str | None = None,
) -> tuple[int, int, int]:
    """Inject GA4/canonical tags into Javadoc HTML files and write sitemap.xml.

    Returns (ga4_injected_count, canonical_injected_count, sitemap_url_count).
    """
    base = base_url.rstrip("/")
    resolved_lastmod = get_git_lastmod() if lastmod is None else _validate_lastmod(lastmod)

    ga4_count = 0
    canonical_count = 0
    sitemap_urls: list[str] = []

    for path in sorted(docs_dir.rglob("*.html")):
        text = path.read_text(encoding="utf-8")
        if "</head>" not in text:
            continue

        rel = path.relative_to(docs_dir)
        url = page_url(rel, base)
        if is_sitemap_page(rel):
            sitemap_urls.append(url)

        inserts: list[str] = []
        if not re.search(r'rel=["\']canonical["\']', text, re.IGNORECASE):
            inserts.append(f'<link rel="canonical" href="{html.escape(url, quote=True)}">')
            canonical_count += 1
        if "G-8L223FGX0D" not in text:
            inserts.append(GA4_SNIPPET)
            ga4_count += 1
        if inserts:
            replacement = "\n".join(inserts) + "\n</head>"
            path.write_text(text.replace("</head>", replacement, 1), encoding="utf-8")

    root_url = f"{base}/"
    if root_url not in sitemap_urls:
        raise SystemExit(f"Missing root URL {root_url!r} in generated sitemap")
    sitemap_urls = [root_url, *(u for u in sitemap_urls if u != root_url)]

    ET.register_namespace("", SITEMAP_NS)
    urlset = ET.Element(f"{{{SITEMAP_NS}}}urlset")
    for url in sitemap_urls:
        url_el = ET.SubElement(urlset, f"{{{SITEMAP_NS}}}url")
        loc_el = ET.SubElement(url_el, f"{{{SITEMAP_NS}}}loc")
        loc_el.text = url
        lastmod_el = ET.SubElement(url_el, f"{{{SITEMAP_NS}}}lastmod")
        lastmod_el.text = resolved_lastmod
    ET.indent(urlset, space="  ")

    sitemap_path = docs_dir / "sitemap.xml"
    ET.ElementTree(urlset).write(sitemap_path, encoding="utf-8", xml_declaration=True)
    sitemap_path.write_text(
        sitemap_path.read_text(encoding="utf-8").rstrip("\n") + "\n",
        encoding="utf-8",
    )

    print(
        f"Injected GA4 into {ga4_count} and canonical links into {canonical_count} Javadoc HTML files"
    )
    print(
        f"Generated {sitemap_path} with {len(sitemap_urls)} URLs (lastmod={resolved_lastmod})"
    )
    return ga4_count, canonical_count, len(sitemap_urls)


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--docs-dir",
        type=Path,
        default=DOCS_DIR,
        help=f"Path to generated Javadoc HTML directory (default: {DOCS_DIR})",
    )
    parser.add_argument(
        "--base-url",
        default=BASE_URL,
        help=f"Public base URL for canonical links and sitemap (default: {BASE_URL})",
    )
    parser.add_argument(
        "--lastmod",
        default=None,
        help="Override W3C Datetime lastmod (default: git log -1 --format=%%cI)",
    )
    args = parser.parse_args(argv)
    prepare_javadoc_site(args.docs_dir, base_url=args.base_url, lastmod=args.lastmod)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

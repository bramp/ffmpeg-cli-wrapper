#!/usr/bin/env python3
"""Unit tests for tools/prepare_javadoc_site.py."""

from __future__ import annotations

import sys
import tempfile
import unittest
import xml.etree.ElementTree as ET
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import prepare_javadoc_site as pjs  # noqa: E402

HTML_TEMPLATE = "<!DOCTYPE html><html><head><title>{title}</title></head><body></body></html>\n"
SITEMAP_NS = f"{{{pjs.SITEMAP_NS}}}"
TEST_LASTMOD = "2026-12-27T08:43:54Z"


def _write_html(root: Path, rel: str, content: str | None = None) -> Path:
    path = root / rel
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content if content is not None else HTML_TEMPLATE.format(title=rel), encoding="utf-8")
    return path


class PrepareJavadocSiteTest(unittest.TestCase):
    def _create_mock_javadoc(self, docs_dir: Path) -> None:
        # Included canonical pages
        for rel in (
            "index.html",
            "net/bramp/ffmpeg/package-summary.html",
            "net/bramp/ffmpeg/FFmpeg.html",
            "net/bramp/ffmpeg/builder/package-summary.html",
            "net/bramp/ffmpeg/builder/FFmpegBuilder.html",
        ):
            _write_html(docs_dir, rel)

        # Excluded root utility pages
        for rel in (
            "search.html",
            "help-doc.html",
            "allclasses-index.html",
            "allpackages-index.html",
            "overview-tree.html",
            "index-all.html",
            "constant-values.html",
            "serialized-form.html",
            "deprecated-list.html",
        ):
            _write_html(docs_dir, rel)

        # Excluded subdirectories and package helper files
        for rel in (
            "src-html/net/bramp/ffmpeg/FFmpeg.html",
            "index-files/index-1.html",
            "script-dir/test.html",
            "resources/test.html",
            "jquery/test.html",
            "legal/test.html",
            "net/bramp/ffmpeg/class-use/FFmpeg.html",
            "net/bramp/ffmpeg/doc-files/diagram.html",
            "net/bramp/ffmpeg/package-tree.html",
            "net/bramp/ffmpeg/package-use.html",
            "net/bramp/ffmpeg/package-frame.html",
            "net/bramp/ffmpeg/custom-use.html",
        ):
            _write_html(docs_dir, rel)

        # Head-less HTML fragment (must be skipped entirely)
        _write_html(docs_dir, "net/bramp/ffmpeg/fragment.html", "<div>fragment</div>\n")

    def test_prepare_injects_tags_generates_sitemap_and_is_idempotent(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            docs_dir = Path(tmp)
            self._create_mock_javadoc(docs_dir)

            ga4_count, canonical_count, url_count = pjs.prepare_javadoc_site(
                docs_dir, lastmod=TEST_LASTMOD
            )
            self.assertEqual(ga4_count, 26)
            self.assertEqual(canonical_count, 26)
            self.assertEqual(url_count, 5)

            root_html = (docs_dir / "index.html").read_text(encoding="utf-8")
            self.assertIn(f'<link rel="canonical" href="{pjs.BASE_URL}/">', root_html)
            self.assertNotIn(f"{pjs.BASE_URL}/index.html", root_html)
            self.assertIn("G-8L223FGX0D", root_html)
            self.assertIn("content_group: 'ffmpeg-cli-wrapper'", root_html)

            class_html = (docs_dir / "net/bramp/ffmpeg/FFmpeg.html").read_text(encoding="utf-8")
            self.assertIn(
                f'<link rel="canonical" href="{pjs.BASE_URL}/net/bramp/ffmpeg/FFmpeg.html">',
                class_html,
            )

            fragment_html = (docs_dir / "net/bramp/ffmpeg/fragment.html").read_text(encoding="utf-8")
            self.assertEqual(fragment_html, "<div>fragment</div>\n")

            sitemap_path = docs_dir / "sitemap.xml"
            root = ET.parse(sitemap_path).getroot()
            self.assertEqual(root.tag, f"{SITEMAP_NS}urlset")

            urls = []
            for url_el in root.findall(f"{SITEMAP_NS}url"):
                loc = url_el.findtext(f"{SITEMAP_NS}loc")
                lastmod = url_el.findtext(f"{SITEMAP_NS}lastmod")
                self.assertIsNotNone(loc)
                self.assertEqual(lastmod, TEST_LASTMOD)
                self.assertIsNone(url_el.find(f"{SITEMAP_NS}priority"))
                self.assertIsNone(url_el.find(f"{SITEMAP_NS}changefreq"))
                urls.append(loc)

            self.assertEqual(
                urls,
                [
                    f"{pjs.BASE_URL}/",
                    f"{pjs.BASE_URL}/net/bramp/ffmpeg/FFmpeg.html",
                    f"{pjs.BASE_URL}/net/bramp/ffmpeg/builder/FFmpegBuilder.html",
                    f"{pjs.BASE_URL}/net/bramp/ffmpeg/builder/package-summary.html",
                    f"{pjs.BASE_URL}/net/bramp/ffmpeg/package-summary.html",
                ],
            )

            # Second run must not duplicate GA4 or canonical tags.
            ga4_count_2, canonical_count_2, url_count_2 = pjs.prepare_javadoc_site(
                docs_dir, lastmod=TEST_LASTMOD
            )
            self.assertEqual((ga4_count_2, canonical_count_2, url_count_2), (0, 0, 5))
            root_html_2 = (docs_dir / "index.html").read_text(encoding="utf-8")
            self.assertEqual(root_html_2.count("G-8L223FGX0D"), 2)
            self.assertEqual(root_html_2.count('rel="canonical"'), 1)

    def test_invalid_lastmod_exits(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            docs_dir = Path(tmp)
            _write_html(docs_dir, "index.html")
            with self.assertRaises(SystemExit):
                pjs.prepare_javadoc_site(docs_dir, lastmod="not-a-date")

    def test_missing_root_index_exits(self) -> None:
        with tempfile.TemporaryDirectory() as tmp:
            docs_dir = Path(tmp)
            _write_html(docs_dir, "net/bramp/ffmpeg/FFmpeg.html")
            with self.assertRaises(SystemExit):
                pjs.prepare_javadoc_site(docs_dir, lastmod=TEST_LASTMOD)


if __name__ == "__main__":
    unittest.main()

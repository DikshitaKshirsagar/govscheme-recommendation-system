import html
import re

TAG = re.compile(r"</?[a-zA-Z][^<>]*>")
LINK = re.compile(r"\[([^\]]+)\]\([^)]*\)")
LINE_MARKER = re.compile(r"^\s*(?:[-*+\u2022\u25cf\u25aa]|#{1,6}|\d+[.)])\s+", re.MULTILINE)
EMPHASIS = re.compile(r"\*+|__+|`+|[\u2022\u25cf\u25aa]")


def clean_text(raw):
    """Turn scheme text containing HTML or markdown into plain text."""
    if not raw:
        return ""
    text = html.unescape(raw)
    text = TAG.sub(" ", text)
    text = LINK.sub(r"\1", text)
    text = LINE_MARKER.sub("", text)
    text = EMPHASIS.sub("", text)
    return " ".join(text.split())

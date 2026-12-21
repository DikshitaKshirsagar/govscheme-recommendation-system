import pytest
from app.utils.text import clean_text


@pytest.mark.parametrize("raw, expected", [
    ("<p>Help for <b>students</b></p>", "Help for students"),
    ("## Benefits\n- Free books\n- Hostel", "Benefits Free books Hostel"),
    ("**Apply** at [the portal](https://example.com)", "Apply at the portal"),
    ("\u2022 Seeds &amp; tools\n\n\u2022   Training", "Seeds & tools Training"),
    ("Income < 2.5 lakh and age > 18", "Income < 2.5 lakh and age > 18"),
    ("", ""),
    (None, ""),
])
def test_clean_text(raw, expected):
    assert clean_text(raw) == expected

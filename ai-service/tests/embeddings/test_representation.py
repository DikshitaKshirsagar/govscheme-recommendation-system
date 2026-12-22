from app.embeddings.representation import build_scheme_text
from app.models.recommend import SchemeSummary


def make(**fields):
    base = {"id": 1, "name": "Student Scholarship", "category": "Education"}
    return SchemeSummary.model_validate({**base, **fields})


def test_builds_text_in_the_agreed_format():
    scheme = make(description="Help for <b>students</b>")

    assert build_scheme_text(scheme) == (
        "Category: Education. Student Scholarship. Help for students"
    )


def test_empty_description_still_gives_valid_text():
    assert build_scheme_text(make(description="")) == (
        "Category: Education. Student Scholarship."
    )

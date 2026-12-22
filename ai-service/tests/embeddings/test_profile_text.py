from app.embeddings.profile_text import build_profile_text
from app.models.recommend import Profile


def make(**fields):
    return Profile.model_validate(fields)


def test_student_profile():
    profile = make(
        userType="STUDENT", age=21, category="OBC",
        education={"educationLevel": "graduation", "course": "B.Sc"},
        income={"annualIncome": 150000}, family={"familySize": 4},
    )

    assert build_profile_text(profile) == (
        "A student aged 21 from the OBC category, studying B.Sc at graduation level, "
        "with an annual income of 150000 rupees, in a family of 4."
    )


def test_farmer_profile():
    profile = make(userType="FARMER", occupation={"occupation": "farming", "landHoldingAcres": 2.5})

    assert build_profile_text(profile) == (
        "A farmer working as farming, holding 2.5 acres of land."
    )


def test_missing_fields_are_left_out():
    assert build_profile_text(make(userType="OTHER")) == "A citizen."


def test_education_with_only_a_level():
    profile = make(userType="STUDENT", education={"educationLevel": "12th"})

    assert build_profile_text(profile) == "A student with 12th education."

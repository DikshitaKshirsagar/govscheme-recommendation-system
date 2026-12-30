from app.embeddings.profile_text import build_profile_text
from app.models.recommend import Profile


def make(**fields):
    return Profile.model_validate(fields)


def test_student_profile():
    profile = make(
        userType="STUDENT", age=21,
        education={"educationLevel": "POST_GRADUATE", "course": "M.Sc"},
        income={"annualIncome": 150000}, family={"familySize": 4},
    )

    assert build_profile_text(profile) == (
        "A student aged 21 studying M.Sc at post graduate level, "
        "with an annual income of 150000 rupees, in a family of 4."
    )


def test_farmer_profile():
    profile = make(userType="FARMER", occupation={"occupation": "FARMER", "landHoldingAcres": 2.5})

    assert build_profile_text(profile) == (
        "A farmer working as farmer, holding 2.5 acres of land."
    )


def test_missing_fields_are_left_out():
    assert build_profile_text(make(userType="OTHER")) == "A citizen."


def test_education_with_only_a_level():
    profile = make(userType="STUDENT", education={"educationLevel": "CLASS_12"})

    assert build_profile_text(profile) == "A student with class 12 education."


def test_sensitive_details_never_appear_in_the_text():
    profile = make(userType="OTHER", age=30, category="SC", gender="FEMALE",
                   belongsToMinority=True, disabilityPercentage=40, rationCardType="BPL")

    assert build_profile_text(profile) == "A citizen aged 30."

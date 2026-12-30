from app.models.recommend import Profile

ROLES = {"STUDENT": "student", "FARMER": "farmer", "OTHER": "citizen"}

# Sensitive details (gender, category, disability, ration card, minority) are
# deliberately NOT used here. Eligibility rules already handle them.


def _words(value: str) -> str:
    """POST_GRADUATE -> post graduate"""
    return value.replace("_", " ").lower()


def build_profile_text(profile: Profile) -> str:
    """Describe the profile as one plain sentence. Missing fields are left out."""
    sentence = f"A {ROLES[profile.user_type]}"
    if profile.age is not None:
        sentence += f" aged {profile.age}"

    clauses = []
    education = profile.education
    if education and education.course and education.education_level:
        clauses.append(f"studying {education.course} at {_words(education.education_level)} level")
    elif education and education.course:
        clauses.append(f"studying {education.course}")
    elif education and education.education_level:
        clauses.append(f"with {_words(education.education_level)} education")

    occupation = profile.occupation
    if occupation and occupation.occupation:
        clauses.append(f"working as {_words(occupation.occupation)}")
    if occupation and occupation.land_holding_acres is not None:
        clauses.append(f"holding {occupation.land_holding_acres:g} acres of land")

    if profile.income and profile.income.annual_income is not None:
        clauses.append(f"with an annual income of {profile.income.annual_income:.0f} rupees")
    if profile.family and profile.family.family_size is not None:
        clauses.append(f"in a family of {profile.family.family_size}")

    if clauses:
        sentence += " " + ", ".join(clauses)
    return sentence + "."

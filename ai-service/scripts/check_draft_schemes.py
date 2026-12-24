import json

from app.utils.income import extract_income_rule
from app.utils.text import clean_text

with open("data/sample_schemes_draft.json", encoding="utf-8") as file:
    schemes = json.load(file)

for scheme in schemes:
    print(f"#{scheme['id']} {scheme['name'][:50]}")
    print("  description:", clean_text(scheme["description"]))
    print("  income rule:", extract_income_rule(scheme["eligibility"]))

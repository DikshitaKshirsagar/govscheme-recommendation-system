import numpy as np

from app.embeddings.representation import build_scheme_text
from app.embeddings.service import get_embedding_service
from app.models.recommend import SchemeSummary

# Sample schemes written for this check. They are not real government schemes.
SCHEMES = {
    "A scholarship": SchemeSummary(
        id=1, name="Merit Scholarship for College Students", category="Education",
        description="Yearly financial support for students with good marks to pay tuition fees."),
    "B fee support": SchemeSummary(
        id=2, name="Tuition Fee Assistance for Students", category="Education",
        description="Helps students from low income families pay college fees and buy books."),
    "C crop loan": SchemeSummary(
        id=3, name="Low Interest Crop Loan for Farmers", category="Financial Assistance",
        description="Short term loans for farmers to buy seeds, fertiliser and equipment."),
}


def similarity(first, second):
    service = get_embedding_service()
    a = service.embed(build_scheme_text(SCHEMES[first]))
    b = service.embed(build_scheme_text(SCHEMES[second]))
    return float(np.dot(a, b) / (np.linalg.norm(a) * np.linalg.norm(b)))


similar = similarity("A scholarship", "B fee support")
different = similarity("A scholarship", "C crop loan")
print(f"Similar pair (A and B):   {similar:.3f}")
print(f"Different pair (A and C): {different:.3f}")
print("PASS: similar pair scores higher" if similar > different + 0.1
      else "CHECK: scores are too close, review the text format")

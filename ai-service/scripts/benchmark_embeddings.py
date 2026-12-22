import time

from app.embeddings.schemes import embed_schemes
from app.embeddings.service import get_embedding_service
from app.models.recommend import SchemeSummary

schemes = [
    SchemeSummary(
        id=i,
        name=f"Sample scheme {i}",
        description="Financial support for eligible students and families " * 5,
        category="Education",
    )
    for i in range(40)
]

get_embedding_service()  # load the model first, so it is not timed
start = time.perf_counter()
embed_schemes(schemes)
print(f"Embedded {len(schemes)} schemes in {time.perf_counter() - start:.2f} seconds")

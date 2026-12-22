import time

from app.embeddings.profile import embed_profile
from app.embeddings.service import get_embedding_service
from app.models.recommend import Profile

profile = Profile(user_type="STUDENT", age=21, category="OBC")
get_embedding_service()  # load the model first, so it is not timed

start = time.perf_counter()
for _ in range(10):
    embed_profile(profile)
print(f"One profile embedding takes {(time.perf_counter() - start) / 10 * 1000:.1f} ms")

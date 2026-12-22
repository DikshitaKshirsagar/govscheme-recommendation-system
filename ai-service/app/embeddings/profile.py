import numpy as np

from app.embeddings.profile_text import build_profile_text
from app.embeddings.service import get_embedding_service
from app.models.recommend import Profile


def embed_profile(profile: Profile) -> np.ndarray:
    """Embed the profile fresh on every call. Nothing is stored between requests."""
    return get_embedding_service().embed(build_profile_text(profile))

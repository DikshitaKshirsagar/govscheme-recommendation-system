from app.embeddings.profile import embed_profile
from app.models.recommend import Profile


def test_profile_embedding_has_384_numbers():
    vector = embed_profile(Profile(user_type="STUDENT", age=20))

    assert vector.shape == (384,)


def test_different_profiles_give_different_vectors():
    student = embed_profile(Profile(user_type="STUDENT", age=20))
    farmer = embed_profile(Profile(user_type="FARMER", age=50))

    assert not (student == farmer).all()

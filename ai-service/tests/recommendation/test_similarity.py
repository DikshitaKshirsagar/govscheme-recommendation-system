import numpy as np
import pytest

from app.recommendation.similarity import similarity_scores


def test_known_similarities():
    profile = np.array([1.0, 0.0])
    schemes = np.array([[1.0, 0.0], [0.0, 1.0], [1.0, 1.0]])

    scores = similarity_scores(profile, schemes)

    assert scores == pytest.approx([1.0, 0.0, 0.7071], abs=1e-3)


def test_opposite_direction_is_clipped_to_zero():
    scores = similarity_scores(np.array([1.0, 0.0]), np.array([[-1.0, 0.0]]))

    assert scores[0] == 0.0


def test_no_schemes_gives_empty_result():
    assert len(similarity_scores(np.array([1.0, 0.0]), np.empty((0, 2)))) == 0

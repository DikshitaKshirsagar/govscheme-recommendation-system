import logging
import time

from fastapi import APIRouter, HTTPException

from app.models.recommend import RankedScheme, RecommendRequest, RecommendResponse
from app.recommendation.ranking import rank

logger = logging.getLogger("ai-service")
router = APIRouter()


@router.post("/ai/recommend", response_model=RecommendResponse)
def recommend(request: RecommendRequest) -> RecommendResponse:
    """Rank the eligible schemes for one profile, best match first."""
    if not request.schemes:
        return RecommendResponse(results=[])

    started = time.perf_counter()
    try:
        ranked = rank(request.schemes, request.profile)
    except Exception:
        # Log the problem, never the profile. The caller falls back to an unranked list.
        logger.exception("Ranking failed for %d schemes", len(request.schemes))
        raise HTTPException(status_code=500, detail="Ranking failed. Please try again later.")

    logger.info("Ranked %d schemes in %.0f ms", len(ranked), (time.perf_counter() - started) * 1000)
    return RecommendResponse(results=[
        RankedScheme(id=item.scheme_id, relevance_score=item.relevance_score, explanation=[])
        for item in ranked
    ])

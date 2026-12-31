from contextlib import asynccontextmanager

from fastapi import FastAPI

from app.api.recommend import router as recommend_router
from app.embeddings.service import get_embedding_service


@asynccontextmanager
async def lifespan(app: FastAPI):
    # Load the model once at startup, so the first request is not slow.
    get_embedding_service()
    yield


app = FastAPI(
    title="Government Scheme AI Service",
    description="Ranks the government schemes a user is eligible for.",
    version="1.0.0",
    lifespan=lifespan,
)
app.include_router(recommend_router)


@app.get("/health")
def health() -> dict[str, str]:
    """Tells the caller that the service is running.

    It does not touch the database or the AI model, so it answers instantly.
    """
    return {"status": "ok"}

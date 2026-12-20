from fastapi import FastAPI

app = FastAPI(
    title="Government Scheme AI Service",
    description="Ranks the government schemes a user is eligible for.",
    version="1.0.0",
)


@app.get("/health")
def health() -> dict[str, str]:
    """Tells the caller that the service is running.

    It does not touch the database or the AI model, so it answers instantly.
    """
    return {"status": "ok"}
# AI Service

Ranks the government schemes a user is eligible for, using text embeddings
and simple rule-match factors. Built with Python and FastAPI.

## What belongs in each package

| Folder | What goes in it |
|---|---|
| `app/api` | FastAPI routes (the URLs, such as `/health` and `/ai/recommend`) |
| `app/models` | Pydantic request and response models |
| `app/services` | The steps that run when a request arrives |
| `app/embeddings` | Loading the MiniLM model and turning text into vectors |
| `app/recommendation` | Similarity, rule-match factors, scoring and ranking |
| `app/utils` | Small helpers, such as the text and income cleaning functions |
| `tests` | Tests. The folders mirror `app/` |

## Run it

```
py -3.12 -m venv venv
.\venv\Scripts\Activate.ps1
pip install -r requirements.txt
uvicorn app.main:app --reload
```

Open http://localhost:8000/docs to see the API.
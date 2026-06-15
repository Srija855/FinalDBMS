from fastapi import FastAPI, Request
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
from sentence_transformers import SentenceTransformer, util
import psycopg2
import httpx

app = FastAPI()

# ==================================================
# CORS
# ==================================================

app.add_middleware(
    CORSMiddleware,
    allow_origins=["http://localhost:5173"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# ==================================================
# AI Semantic Search Model
# ==================================================

model = SentenceTransformer("all-MiniLM-L6-v2")

# ==================================================
# PostgreSQL Configuration
# ==================================================

DB_CONFIG = {
    "host": "localhost",
    "database": "multicategorydb",
    "user": "postgres",
    "password": "root"
}

# ==================================================
# Spring Boot Backend URL
# ==================================================

SPRING_URL = "http://localhost:8081/"

# ==================================================
# Request Models
# ==================================================

class SearchQuery(BaseModel):
    query: str

# ==================================================
# Database Functions
# ==================================================

def get_products():
    conn = psycopg2.connect(**DB_CONFIG)
    cursor = conn.cursor()

    cursor.execute("""
        SELECT id,
               category_id,
               item_name,
               description,
               price,
               image_url
        FROM items
    """)

    rows = cursor.fetchall()

    cursor.close()
    conn.close()

    products = []

    for row in rows:
        products.append({
            "id": row[0],
            "categoryId": row[1],
            "itemName": row[2],
            "description": row[3],
            "price": row[4],
            "imageUrl": row[5]
        })

    return products

# ==================================================
# Home API
# ==================================================

@app.get("/")
def home():
    return {
        "message": "MultiCategorySearch API Running 🚀"
    }

# ==================================================
# Semantic Search API
# ==================================================

@app.post("/semantic-search")
def semantic_search(data: SearchQuery):

    products = get_products()

    query_embedding = model.encode(
        data.query,
        convert_to_tensor=True
    )

    results = []

    for product in products:

        searchable_text = (
            product["itemName"] + " " +
            product["description"]
        )

        product_embedding = model.encode(
            searchable_text,
            convert_to_tensor=True
        )

        score = util.cos_sim(
            query_embedding,
            product_embedding
        ).item()

        results.append({
            "product": product,
            "score": score
        })

    results.sort(
        key=lambda x: x["score"],
        reverse=True
    )

    return results[:5]

# ==================================================
# SPRING BOOT GATEWAY APIS
# ==================================================

@app.post("/productservice/signin")
async def signin(data: dict):

    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + "user/signin",
            json=data
        )

    return response.json()


# ==================================================
# ADMIN PRODUCTS
# ==================================================

@app.get("/productservice/products")
async def get_all_products(request: Request):

    token = request.headers.get("Authorization")

    if not token:
        return {"error": "Authorization header missing"}

    async with httpx.AsyncClient() as client:
        response = await client.get(
    SPRING_URL + "products"
)

    return response.json()


@app.post("/productservice/products")
async def add_product(
    data: dict,
    request: Request
):

    token = request.headers.get("Authorization")

    if not token:
        return {"error": "Authorization header missing"}

    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + "admin/products",
            json=data,
            headers={
                "Authorization": token
            }
        )

    return response.json()


@app.put("/productservice/products/{product_id}")
async def update_product(
    product_id: int,
    data: dict,
    request: Request
):

    token = request.headers.get("Authorization")

    async with httpx.AsyncClient() as client:
        response = await client.put(
            SPRING_URL + f"admin/products/{product_id}",
            json=data,
            headers={"Authorization": token}
        )

    return response.json()


@app.delete("/productservice/products/{product_id}")
async def delete_product(product_id: int, request: Request):

    print("DELETE REQUEST:", product_id)

    token = request.headers.get("Authorization")

    async with httpx.AsyncClient() as client:
        response = await client.delete(
            SPRING_URL + f"admin/products/{product_id}",
            headers={"Authorization": token}
        )

    print("SPRING STATUS:", response.status_code)

    return {
        "status": response.status_code,
        "message": "deleted"
    }


# ==================================================
# ADMIN USERS
# ==================================================

@app.get("/productservice/users")
async def get_users(request: Request):

    token = request.headers.get("Authorization")

    async with httpx.AsyncClient() as client:
        response = await client.get(
            SPRING_URL + "admin/users",
            headers={"Authorization": token}
        )

    return response.json()




    return response.json() # ==================================================
# Run FastAPI with python main.py
# ==================================================

if __name__ == "__main__":
    import uvicorn

    uvicorn.run(
        "main:app",
        host="127.0.0.1",
        port=8000,
        reload=True
    )
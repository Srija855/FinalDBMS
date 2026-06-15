from fastapi import APIRouter
import httpx

router = APIRouter(prefix="/productservice")

SPRING_URL = "http://localhost:8081/"


@router.post("/signin")
async def signin(data: dict):
    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + "user/signin",
            json=data
        )

    return response.json()


@router.post("/signup")
async def signup(data: dict):
    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + "user/signup",
            json=data
        )

    return response.json()


@router.get("/products")
async def get_products():
    async with httpx.AsyncClient() as client:
        response = await client.get(
            SPRING_URL + "admin/products"
        )

    return response.json()


@router.get("/users")
async def get_users():
    async with httpx.AsyncClient() as client:
        response = await client.get(
            SPRING_URL + "admin/users"
        )

    return response.json()


@router.post("/products")
async def add_product(data: dict):
    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + "admin/products",
            json=data
        )

    return response.json()


@router.put("/products/{id}")
async def update_product(id: int, data: dict):
    async with httpx.AsyncClient() as client:
        response = await client.put(
            SPRING_URL + f"admin/products/{id}",
            json=data
        )

    return response.json()


@router.delete("/products/{id}")
async def delete_product(id: int):
    async with httpx.AsyncClient() as client:
        response = await client.delete(
            SPRING_URL + f"admin/products/{id}"
        )

    return response.json()


@router.get("/wishlist/{user_id}")
async def get_wishlist(user_id: int):
    async with httpx.AsyncClient() as client:
        response = await client.get(
            SPRING_URL + f"wishlist/{user_id}"
        )

    return response.json()


@router.post("/wishlist/add")
async def add_wishlist(userId: int, productId: int):
    async with httpx.AsyncClient() as client:
        response = await client.post(
            SPRING_URL + f"wishlist/add?userId={userId}&productId={productId}"
        )

    return response.json()


@router.delete("/wishlist/remove")
async def remove_wishlist(userId: int, productId: int):
    async with httpx.AsyncClient() as client:
        response = await client.delete(
            SPRING_URL + f"wishlist/remove?userId={userId}&productId={productId}"
        )

    return response.json()
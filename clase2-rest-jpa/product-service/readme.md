# Tarea · CRUD básico de productos

## Requerimientos funcionales

- `POST /api/products` crea un producto con los campos `name`, `description`, `price`, `stock`.
screenshots/POST.png
- `GET /api/products` lista todos los productos y permite filtrar por nombre con `?name=`.
screenshots/GET.png

- `GET /api/products/{id}` devuelve un producto por su identificador.
screenshots/GET_NAME.png
- `PUT /api/products/{id}` actualiza un producto existente (todos los campos).
screenshots/PUT.png
- `DELETE /api/products/{id}` elimina un producto.

screenshots/DELETE.png


## Como iniciar la BD:

- Crear un archivo docker-compose.yml  con el sgte contenido:
services:
  postgres:
    image: postgres:15-alpine
    container_name: product-db
    restart: unless-stopped
    environment:
      POSTGRES_DB: product_db
      POSTGRES_USER: product_user
      POSTGRES_PASSWORD: product_password
    ports:
      - "5432:5432"
    volumes:
      - postgres-data:/var/lib/postgresql/data

volumes:
  postgres-data:
## Como persistir la BD:
Se realiza con "volumes"

## Como iniciar y detener  la BD:
Debe ejecutarse desde INtelliJ, posterior a ello valdiar que el peurto este abierto:
screenshots/iniciodb.png
screenshots/puerto.png

Para detenerla bastaara con detener el contendor: docker stop product-db

---

## Entregables
1. Repositorio público con:
   - Código fuente actualizado (`ProductController`, `Product` y cualquier ajuste menores).
   - `README.md` dentro de `clase2-rest-jpa/` con pasos, comandos y capturas.
   - Colección Postman o cURLs documentados para probar cada endpoint.
   CLASE2curso es el nombre del archivop
2. Archivo `.env.sample` si utilizas variables de entorno adicionales.

---
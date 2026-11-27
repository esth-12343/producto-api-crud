# CRUD de Productos: Spring Boot REST + Google Apps Script

## Backend (Spring Boot 4, Java 21, JPA, H2)
Entidad `Producto` (tabla `productos`): `id`, `nombre`, `precio`, `stock`.

| Operación | Método | Endpoint |
|---|---|---|
| Listar | GET | `/api/productos` |
| Obtener | GET | `/api/productos/{id}` |
| Crear | POST | `/api/productos` |
| Actualizar | PUT | `/api/productos/{id}` |
| Eliminar | DELETE | `/api/productos/{id}` |

Ejecutar local: `./mvnw spring-boot:run` → http://localhost:8080/api/productos
Despliegue: GitHub Codespaces (`.devcontainer`), puerto 8080 público. Alternativa: Docker (`Dockerfile`).

## Frontend (Google Apps Script)
Carpeta `appscript/`:
- `Code.gs`: invoca la API con `UrlFetchApp.fetch` (GET/POST/PUT/DELETE).
- `Index.html`: página web con formulario y tabla; llama al servidor con `google.script.run`.

Flujo: Navegador → `google.script.run` → `Code.gs` (UrlFetchApp) → API REST Spring Boot → BD H2.

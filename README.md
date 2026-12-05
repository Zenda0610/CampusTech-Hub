# CampusTechHub

API REST de talleres y mentorías. El backend usa Java 21, Spring Boot, Gradle y PostgreSQL. El cliente web consume la API desde un origen separado. Swagger permite probar el backend desde el navegador.

## Ejecutar en Windows

1. Inicia PostgreSQL y crea una base llamada `campustech`.
2. Copia `.env.example` a `.env`, junto a `build.gradle`. Configura `DB_URL` con `jdbc:postgresql://localhost:5432/campustech`, y completa `DB_USER` y `DB_PASSWORD`.
3. Completa `ADMIN_NAME`, `ADMIN_EMAIL` y `ADMIN_PASSWORD`. El primer administrador se crea al arrancar si su correo está disponible. Para una instalación local de demostración puedes usar `admin@campustech.local` y asignarle una contraseña propia en `.env`.
4. Genera 32 bytes aleatorios con el siguiente comando de PowerShell y copia el resultado a `JWT_SECRET_BASE64` en `.env`.

   ```powershell
   [Convert]::ToBase64String([System.Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
   ```

5. Ejecuta `.\gradlew.bat bootRun` desde la raíz. En Linux o macOS usa `./gradlew bootRun`.
6. Abre [Swagger UI](http://localhost:8080/swagger-ui.html). Ejecuta `POST /api/auth/login` con el correo y la contraseña del administrador. Copia el campo `token` en **Authorize**.

Para desarrollo, el backend permite peticiones desde `http://localhost:5500`, `http://127.0.0.1:5500` y `http://localhost:3000`. Si tienes el cliente web en otra ubicación, sírvelo desde uno de esos orígenes y envía el token en `Authorization: Bearer <token>`.

## Cliente web

Con el backend activo, abre otra terminal en la raíz y ejecuta:

```powershell
python -m http.server 5500 --bind 127.0.0.1 --directory frontend
```

También puedes usar Live Server en el puerto 5500. Abre [CampusTechHub](http://127.0.0.1:5500/) e inicia sesión con el administrador de tu `.env` o con una cuenta creada desde el panel. Si tu backend usa otro puerto, cambia el valor de `api-base` en `frontend/index.html`.


## Rutas principales

| Método y ruta | Acceso |
|---|---|
| `POST /api/auth/login` | Público |
| `GET /api/workshops` y `GET /api/workshops/{id}` | ADMIN y USER |
| `POST /api/users` y `POST /api/workshops` | ADMIN |
| `PUT /api/workshops/{id}` y `PATCH /api/workshops/{id}/status` | ADMIN |
| `GET /api/workshops/{id}/enrollments` | ADMIN |
| `POST /api/workshops/{id}/enroll` y `DELETE /api/workshops/{id}/enroll` | USER |
| `GET /api/enrollments/my` | USER |

Para crear una cuenta desde Swagger, envía `name`, `email`, `password` y `role` en `POST /api/users`. Usa `USER` para comprobar el flujo de inscripción. El listado de talleres admite los filtros `status` y `category`.

## Pruebas

Ejecuta `.\gradlew.bat test`. La suite usa H2 en memoria y sus propias credenciales ficticias. Cubre login, permisos, validación, CORS, OpenAPI, el flujo de talleres e inscripciones y dos peticiones concurrentes por el último cupo.

## Ramas del equipo

| Cuenta de GitHub | Rama |
|---|---|
| Zenda0610 | `David` |
| CastroMariaJ | `Maria` |
| GabrielaRincon06 | `Gaby` |
| johanserrano200613 | `johan` |

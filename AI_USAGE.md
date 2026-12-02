# Registro de uso de IA

## 2026-12-02 · Rama `johan`

- **Herramienta:** ChatGPT (Topito, asistente de Johan).
- **Solicitud resumida:** preparar generación y validación de JWT con pruebas, sin conectar filtros, login, controladores ni endpoints.
- **Archivos:** `build.gradle`, `security/JwtService.java` y `security/JwtServiceTest.java`.
- **Alcance:** el servicio no está registrado como bean y no modifica las rutas ni requiere variables nuevas para arrancar. La clave se recibe al crear el servicio y no se incluye en el repositorio.
- **Verificación de esta fase:** `bash gradlew test --tests '*JwtServiceTest'`. Resultado: 5 pruebas aprobadas. Las pruebas cubren los roles del dominio, la caducidad, la firma, el emisor, el destinatario, el formato y el tamaño mínimo de la clave.

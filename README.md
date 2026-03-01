# API de Postres

## Tecnologías y Herramientas utilizadas 
* **Lenguaje**: Java 17 (JDK).
* **Framework**: Spring Boot 3.x (Ecosistema para desarrollo ágil de APIs).
* **Seguridad**: Spring Security + OAuth2 Resource Server para validación de JWT.
* **Base de Datos**: MySQL 8.0 para almacenamiento persistente.
* **Contenedores**: Docker y Docker Compose para asegurar que el proyecto se pueda abrir en cualquier luagr.
* **Documentación**: Swagger UI (OpenAPI 3) para pruebas interactivas de los endpoints.

---

## Explicación Técnica de los Archivos

### Lógica de Negocio (Carpeta `src/main/java/com/postres/api`) 
* **`ApiApplication.java`**: La clase principal, es el punto de entrada que arranca todo el framework de Spring Boot.
* **`Postre.java`**: Representa la entidad en la base de datos. Define los atributos del producto: ID, nombre y precio.
* **`PostreRepository.java`**: Capa de acceso a datos que extiende de `JpaRepository`, permitiendo realizar operaciones CRUD sin escribir SQL manual.
* **`PostreController.java`**: Orquestador de las peticiones HTTP. Define los métodos `GET`, `POST`, `PUT` y `DELETE` para gestionar los postres.
* **`SecurityConfig.java`**: El "guardián" del sistema. Configura los filtros de seguridad, define las rutas protegidas y contiene el `JwtDecoder` que valida las credenciales de acceso.
* **`Usuario.java`**: Es la entidad de seguridad que define la tabla en MYSQL donde se guardan los nombre de usuario y contraseñas.
* **`UsuarioRepository.java`**: Es el bsucador de credenciales es el que usa `AuthController` para ir a la base de datos y preguntar si existe.
* **`AuthController.java`**: Endpoint especializado para el inicio de sesión que simula la entrega de un Token JWT tras la autenticación.



### Infraestructura y Configuración
* **`Dockerfile`**: Archivo de configuración que indica a Docker cómo compilar el código Java y convertirlo en una imagen ejecutable.
* **`docker-compose.yml`**: Define y levanta dos servicios: la base de datos MySQL (`postres-db`) y la API Java (`postres-api`), conectándolos mediante variables de entorno.
* **`pom.xml`**: Archivo de configuración de Maven que gestiona todas las dependencias y librerías del proyecto.

## NOTA: 
Las carpetas sin uso se debe a que es la estructura estándar de paquetes en Java y por ello hay una dentro de otro y asi. 
---

## Flujo de Seguridad (JWT)
Para garantizar que solo usuarios autorizados realicen cambios, se implementó el siguiente flujo:
1. **Obtención**: Se solicita el token en el endpoint `/auth/login`.
2. **Inyección**: Se copia el token `Token_JWT_Generado_Para_danna` y se ingresa en el botón **Authorize** de Swagger.
3. **Validación**: Una vez autorizado, el servidor permite el acceso a las funciones de creación, edición y borrado.

---

## Instrucciones de Ejecución
1. Abrir una terminal en la carpeta raíz del proyecto.
2. Ejecutar el comando para compilar y levantar los servicios:
   ```bash
   docker compose up --build
3. Abrir la interfaz de Swagger en el navegador:
   http://localhost:8080/swagger-ui/index.html
4. Registrarse y obtener tu token para tener acceso.

---
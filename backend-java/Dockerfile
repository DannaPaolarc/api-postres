# FROM: Define la imagen base de Java 17 (JDK) sobre una versión ligera de Linux (Alpine).
FROM eclipse-temurin:17-jdk-alpine

# WORKDIR: Crea y establece la carpeta /app como el directorio de trabajo dentro del contenedor.
WORKDIR /app

# COPY: Copia todos los archivos de tu proyecto local hacia el interior del contenedor.
COPY . .

# RUN apk: Instala Maven dentro del contenedor para poder compilar el código Java.
RUN apk add --no-cache maven

# RUN mvn: Compila el proyecto y genera el archivo .jar saltándose las pruebas unitarias para ir más rápido.
RUN mvn clean package -DskipTests

# EXPOSE: Avisa que la aplicación escuchará peticiones en el puerto 8080 (el de Swagger).
EXPOSE 8080

# ENTRYPOINT: Es el comando final que ejecuta la API cuando el contenedor se enciende en Docker Desktop.
ENTRYPOINT ["java", "-jar", "target/api-0.0.1-SNAPSHOT.jar"]
package com.postres.api;

// Le dice a Java que este proyecto es una aplicación de Spring Boot.
// Activa la configuración automática de la base de datos MySQL en Docker.
// También escanea automáticamente todos tus controladores (Postre y Auth) para que salgan en Swagger.
import org.springframework.boot.SpringApplication; 
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiApplication {
    public static void main(String[] args) { 
        
        SpringApplication.run(ApiApplication.class, args); // SpringApplication es el comando que enciende el servidor, puerto 8080 para que swagger fucnione 
        
        // entra en  MySQL de Docker Desktop.
    }
}
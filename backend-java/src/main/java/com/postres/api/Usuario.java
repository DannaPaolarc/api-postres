package com.postres.api;

import jakarta.persistence.*;

@Entity //Esta anotación le avisa a Spring Data JPA que esta clase debe ser una tabla en MySQL y se crea la tabla usuaario automaticamnete 
public class Usuario {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Estos campos almacenan las credenciales en Swagger.
    private String username;
    private String password;
    
    // Getters y Setters: Permiten que el AuthController lea el usuario y la contraseña para el Login.
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
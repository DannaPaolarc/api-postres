package com.postres.api;

import jakarta.persistence.*;

@Entity //Le dice a Spring Boot que esta clase representa una tabla en la base de datos
public class Postre {

    @Id // llave primaria 
    @GeneratedValue(strategy = GenerationType.IDENTITY) // el id sera autoincremental 
    private Long id;

    // Estos son los atributos del postre que aparecerán en Swagger nombre y precio
    private String nombre;
    private Double precio;

    // Métodos Getters y Setters: Son necesarios para que Java pueda leer y escribir los datos.
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}
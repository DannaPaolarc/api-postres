package com.postres.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Define que esta clase maneja las peticiones HTTP (GET, POST, etc.)
@RequestMapping("/api/postres") // todas las rutas de postres empezarán con /api/postres
public class PostreController {

    @Autowired  //Conecta automáticamente este controlador con el Repositorio para usar la DB
    private PostreRepository repository;

    @GetMapping  // para ejecutar 
    public List<Postre> listar() {  //devuelve la lista de todos los postres guardados 
        return repository.findAll(); 
    }

    @PostMapping  //permite crear un nuevo postre 
    public Postre crear(@RequestParam String nombre, @RequestParam Double precio) { //hace que aparescan las cajas de texto 
        Postre p = new Postre(); 
        p.setNombre(nombre); 
        p.setPrecio(precio); 
        return repository.save(p); // Guarda el postre permanentemente en Docker
    }

    @PutMapping("/{id}")  //para editar un postre que exista con su id 
    public Postre actualizar(@PathVariable Long id, @RequestParam String nombre, @RequestParam Double precio) {
        // Busca el postre por id si no lo encuentra lanza un error
        Postre p = repository.findById(id).orElseThrow(); 
        p.setNombre(nombre); 
        p.setPrecio(precio); 
        return repository.save(p); 
    }

    @DeleteMapping("/{id}")  // borra un postre de la base de datos en docker por su id 
    public void eliminar(@PathVariable Long id) { 
        repository.deleteById(id); 
    }
}
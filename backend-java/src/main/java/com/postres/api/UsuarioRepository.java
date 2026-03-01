package com.postres.api;

import org.springframework.data.jpa.repository.JpaRepository;

//Esta interfaz es el motor de búsqueda de usuarios en MySQL la de JpaRepository
// Al extender JpaRepository, Spring Boot crea automáticamente todo el código para conectar con Docker.
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    //Permite buscar a un usuario en la base de datos usando solo su nombre de usuario ademas que AuthController para verificar si el usuario que intenta loguearse realmente existe
    Usuario findByUsername(String username); 
}
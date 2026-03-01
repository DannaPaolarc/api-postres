package com.postres.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository //indica que esat interfaz es un componente de acceso a datos DAO y Spring Boot la detecta automáticamente al iniciar la aplicación
public interface PostreRepository extends JpaRepository<Postre, Long> {

}
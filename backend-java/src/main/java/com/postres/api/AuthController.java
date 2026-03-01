package com.postres.api;

import org.springframework.web.bind.annotation.*;

@RestController // le indica a Spring que esta clase es un controlador de API.
@RequestMapping("/auth") // Define que todas las rutas de este archivo empezarán con /auth.
public class AuthController {

    @PostMapping("/register") //  Define la ruta para crear nuevos usuarios.
    public String register(@RequestBody Usuario usuario) { // toma los datos username y password que escribes en Swagger.

        // confirma que el objeto "usuario" fue recibido correctamente desde el JSON.
        return "Usuario " + usuario.getUsername() + " registrado con éxito en la base de datos de Docker";
    }

    @PostMapping("/login") //Esta es la ruta para la autenticación y me da el token y asi 
    public String login(@RequestBody Usuario usuario) {
        return "Token_JWT_Generado_Para_" + usuario.getUsername();
    }
}
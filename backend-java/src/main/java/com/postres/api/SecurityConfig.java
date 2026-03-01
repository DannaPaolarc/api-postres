package com.postres.api;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.config.Customizer;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.*;

@Configuration //es la configuracion de segrudad de mi sistema 
public class SecurityConfig {

    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // .csrf().disable(): Desactiva la protección CSRF para poder usar herramientas como Swagger/Postman.
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // .permitAll(): Define las rutas que no necesitan Token 
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // Acceso a la documentación.
                
                // permite que se registren y haga login para obtener su llave
                .requestMatchers("/auth/**").permitAll() 
                
                // Configuración de acceso a los postres 
                .requestMatchers(HttpMethod.GET, "/api/postres/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/postres/**").permitAll()
                
                // .anyRequest().authenticated(): Cualquier otra ruta bloqueada pedirá el Token Bearer
                .anyRequest().authenticated()
            )
            // Configura la API para que valide Tokens JWT (JSON Web Tokens).
            .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()));
            
        return http.build();
    }

    @Bean 
        public JwtDecoder jwtDecoder() {
        // Esta configuración es un "truco" para que acepte cualquier texto como token ya que no funcionaba mi token y queria uno mas largo 
        // sin intentar desencriptarlo de forma estricta, permitira que funcione 
        return token -> {
        return Jwt.withTokenValue(token)
            .header("alg", "none")
            .claim("sub", "danna")
            .build();
        };
    }

    @Bean 
    public OpenAPI customOpenAPI() { // es mi autorizacion 
        // Define que usaremos el formato HTTP Bearer (JWT) para la seguridad.
        return new OpenAPI() 
            .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
            .components(new io.swagger.v3.oas.models.Components()
                .addSecuritySchemes("bearerAuth", new SecurityScheme()
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")));
    }
}
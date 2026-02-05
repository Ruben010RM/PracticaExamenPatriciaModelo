package com.example.practicaexamen2.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        // Configuración pensada para aplicación web (MVC) con Spring Security.
        // En una API REST stateless normalmente se usaría JWT y configuración sin sesión. Usando JWT y un filtro propio para el(creando nosotros tokens y verificando usuarios)
        //Si usaramos OAuth no haria falta nii filtro personaliizado ni nada, la dependencia y sus metods gestionan los tokens automatiicamente, los usuarios
        //Se almacenan en BBDD dedicadas propias del servicio contratado/usado, generando allii el token y SpringBoot solo lo verfica y sustrae los roles
        http.authorizeHttpRequests(auth ->
            auth.requestMatchers("/alumno/delete/**").hasRole("ADMIN")
            .requestMatchers("/alumno/new", "/alumno/new/submit", "/alumno/{id}" ).hasAnyRole("ADMIN", "PROFE")
            .requestMatchers("/alumno/list").permitAll()
            .anyRequest().permitAll()
        )
        // Deshabilitamos CSRF porque, por defecto, no permite métodos PUT, POST, DELETE desde orígenes externos.
        // En una API REST sin estado (stateless) que usa tokens (por ejemplo JWT) en cabeceras, CSRF no es necesario prque la validacion es por Token
        .csrf(csrf -> csrf.disable());
        return http.build();
    }
}

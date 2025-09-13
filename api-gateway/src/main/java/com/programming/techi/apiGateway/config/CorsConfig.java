package com.programming.techi.apiGateway.config;


import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")  // Chemin des endpoints de votre API
                .allowedOrigins("http://localhost:4200")  // URL de votre application Angular
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*")  // Permet tous les en-têtes
                .allowCredentials(true);  // Autorise les cookies (si nécessaire)
    }
}

package com.example.microserviciob.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/microB")
public class MicroserviciobController{

    @GetMapping("/saludo")
    public String recibirMensaje(@RequestParam String mensaje) {
        System.out.println("📩 Mensaje recibido desde A: " + mensaje);
        return "Hola desde Microservicio B, recibí: " + mensaje;
    }

    @GetMapping("/enviar-a")
    public String enviarAMicroservicioA(@RequestParam String mensaje) {

    WebClient webClient = WebClient.create("http://localhost:8080");

    String respuesta = webClient.get()
            .uri("/api/v1/libros/recibir?mensaje={mensaje}", mensaje)
            .retrieve()
            .bodyToMono(String.class)
            .block();

    return "B envió a A y recibió: " + respuesta;
}
}
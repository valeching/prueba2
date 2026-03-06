package com.example.prueba2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

//Un controlador se encarga de recibir las solicitudes del navegador y devolver respuestas, normalmente páginas web

@Controller //programacion orientada a aspectos, se utiliza para que comporte como un controlador, se usa para definir rutas dentro de mi controlador, debe manejar esta clase para responder solicitudes web.
public class controller {
    private int counter = 0;

    
    @GetMapping("/") //ruta raiz , se usa para definir una ruta en la raiz del programa, se obtienen datos
    public String home(Model model) {
        model.addAttribute("counter", counter);
        model.addAttribute("message","Mi primer aplicación en SpringBoot.");
        return "index";
    }

    @PostMapping("/incrementar") //es para enviar datos
    public String incrementar() {
        counter++;
        return "redirect:/";
    }
    
    @PostMapping("/reset")
    public String reseString() {
        counter = 0;
        return "redirect:/";
    }
    
    
}

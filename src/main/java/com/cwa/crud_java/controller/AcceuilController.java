package com.cwa.crud_java.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class AcceuilController {
    @GetMapping("/")
    public Map<String, String> acceuil(){
        return Map.of("message", "Bienvenue dans l'api de gestion des vehicules");
    }

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello, world!");
    }

}

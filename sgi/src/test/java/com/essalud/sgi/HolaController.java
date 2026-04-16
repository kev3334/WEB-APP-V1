package com.essalud.sgi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    @GetMapping("/")
    public String inicio() {
        return "Hola, proyecto Spring Boot está funcionando";
    }

}

package com.universidad.estudiantes.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Redirige la raiz "/" al listado de estudiantes para evitar la pagina
 * por defecto "Whitelabel Error".
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/estudiantes";
    }
}

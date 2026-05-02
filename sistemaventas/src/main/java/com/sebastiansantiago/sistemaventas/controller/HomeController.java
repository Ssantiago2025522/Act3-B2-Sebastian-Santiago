package com.sebastiansantiago.sistemaventas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
        return "home";
    }

    @GetMapping("/")
    public String inicio(Principal principal) {
        if (principal != null) {
            return "redirect:/home";
        }
        return "redirect:/login";
    }

    @GetMapping("/usuarios")
    public String usuarios(Model model) {
        return "usuarios";
    }

    @GetMapping("/clientes")
    public String clientes(Model model) {
        return "clientes";
    }

    @GetMapping("/productos")
    public String productos(Model model) {
        return "productos";
    }
}

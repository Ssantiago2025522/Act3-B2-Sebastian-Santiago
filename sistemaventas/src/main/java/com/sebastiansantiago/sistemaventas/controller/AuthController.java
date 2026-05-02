package com.sebastiansantiago.sistemaventas.controller;

import com.sebastiansantiago.sistemaventas.entity.Usuarios;
import com.sebastiansantiago.sistemaventas.service.UsuariosService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UsuariosService usuariosService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UsuariosService usuariosService,
                          PasswordEncoder passwordEncoder) {
        this.usuariosService = usuariosService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/registro")
    public String registro(Model model){
        model.addAttribute("usuario", new Usuarios());
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(
            @Valid @ModelAttribute("usuario") Usuarios usuario,
            BindingResult result,
            Model model) {

        if (usuariosService.existePorUsername(usuario.getUsername())) {
            result.rejectValue("username", "error.usuario", "El usuario ya existe");
            return "registro";
        }

        System.out.println("entrando a registro");

        if (result.hasErrors()) {
            result.getAllErrors().forEach(e -> System.out.println(e.getDefaultMessage()));
            return "registro";
        }

        try {
            usuario.setRol("ROLE_USER");
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            usuario.setEstado(1);

            usuariosService.crear(usuario);

            System.out.println("usuario registrado");

        } catch (Exception e) {
            System.out.println("ERROR AL GUARDAR");
            e.printStackTrace();
            return "registro";
        }

        return "redirect:/home";
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
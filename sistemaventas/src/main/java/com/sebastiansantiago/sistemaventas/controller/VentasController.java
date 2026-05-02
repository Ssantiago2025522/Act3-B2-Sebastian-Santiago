package com.sebastiansantiago.sistemaventas.controller;

import com.sebastiansantiago.sistemaventas.entity.Ventas;
import com.sebastiansantiago.sistemaventas.service.VentasService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@Validated
@RequestMapping("/api/ventas")
public class VentasController {

    private final VentasService ventasService;

    public VentasController(VentasService ventasService) {
        this.ventasService = ventasService;
    }

    @GetMapping("/get")
    public String listar(Model model) {
        model.addAttribute("ventas", ventasService.listar());
        model.addAttribute("venta", new Ventas());
        return "ventas";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("venta", new Ventas());
        model.addAttribute("modoEdicion", false);
        return "venta-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("venta") Ventas venta,
                        BindingResult result,
                        Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", false);
            return "venta-form";
        }

        ventasService.crear(venta);
        return "redirect:/api/ventas/get";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Ventas v = ventasService.buscarPorId(id);
        model.addAttribute("venta", v);
        model.addAttribute("modoEdicion", true);
        return "venta-form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id,
                             @Valid @ModelAttribute("venta") Ventas venta,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "venta-form";
        }

        ventasService.actualizar(venta, id);
        return "redirect:/api/ventas/get";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        ventasService.eliminar(id);
        return "redirect:/api/ventas/get";
    }
}

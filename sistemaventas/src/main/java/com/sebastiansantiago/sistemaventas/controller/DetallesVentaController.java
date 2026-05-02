package com.sebastiansantiago.sistemaventas.controller;

import com.sebastiansantiago.sistemaventas.entity.DetallesVenta;
import com.sebastiansantiago.sistemaventas.service.DetallesVentasService;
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
@RequestMapping("/api/detallesVenta")
public class DetallesVentaController {

    private final DetallesVentasService detallesVentaService;

    public DetallesVentaController(DetallesVentasService detallesVentaService) {
        this.detallesVentaService = detallesVentaService;
    }

    @GetMapping("/get")
    public String listar(Model model) {
        model.addAttribute("detalles", detallesVentaService.listar());
        model.addAttribute("detalle", new DetallesVenta());
        return "detallesVenta";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("detalle", new DetallesVenta());
        model.addAttribute("modoEdicion", false);
        return "detalle-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("detalle") DetallesVenta detalle,
                        BindingResult result,
                        Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", false);
            return "detalle-form";
        }

        detallesVentaService.crear(detalle);
        return "redirect:/api/detallesVenta/get";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        DetallesVenta d = detallesVentaService.buscarPorId(id);
        model.addAttribute("detalle", d);
        model.addAttribute("modoEdicion", true);
        return "detalle-form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id,
                             @Valid @ModelAttribute("detalle") DetallesVenta detalle,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "detalle-form";
        }

        detallesVentaService.actualizar(detalle, id);
        return "redirect:/api/detallesVenta/get";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        detallesVentaService.eliminar(id);
        return "redirect:/api/detallesVenta/get";
    }
}

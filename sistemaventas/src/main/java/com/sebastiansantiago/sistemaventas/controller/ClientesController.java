package com.sebastiansantiago.sistemaventas.controller;

import com.sebastiansantiago.sistemaventas.entity.Clientes;
import com.sebastiansantiago.sistemaventas.service.ClientesService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@Validated
@RequestMapping("/api/clientes")
public class ClientesController {

    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    @GetMapping("/get")
    public String listar(Model model) {
        model.addAttribute("clientes", clientesService.listar());
        model.addAttribute("cliente", new Clientes());
        return "clientes";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cliente", new Clientes());
        model.addAttribute("modoEdicion", false);
        return "cliente-form";
    }

    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("cliente") Clientes cliente,
                        BindingResult result,
                        Model model) {

        if (result.hasErrors()) {
            model.addAttribute("clientes", clientesService.listar()); // ← añadir esto
            model.addAttribute("modoEdicion", false);
            return "cliente-form";
        }

        cliente.setEstado(1);

        clientesService.crear(cliente);
        return "redirect:/api/clientes/get";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Clientes cliente = clientesService.buscarPorId(id);

        model.addAttribute("cliente", cliente);
        model.addAttribute("modoEdicion", true);

        return "cliente-form";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id,
                             @Valid @ModelAttribute("cliente") Clientes cliente,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", true);
            return "cliente-form";
        }

        clientesService.actualizar(cliente, id);
        return "redirect:/api/clientes/get";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        clientesService.eliminar(id);
        return "redirect:/api/clientes/get";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false) Integer id, Model model) {

        model.addAttribute("cliente", new Clientes());

        if (id == null) {
            model.addAttribute("clientes", clientesService.listar());
            return "clientes";
        }

        try {
            Clientes c = clientesService.buscarPorId(id);
            model.addAttribute("clientes", List.of(c));
        } catch (Exception e) {
            model.addAttribute("clientes", clientesService.listar());
            model.addAttribute("error", "Cliente no encontrado con id: " + id);
        }

        return "clientes";
    }
}
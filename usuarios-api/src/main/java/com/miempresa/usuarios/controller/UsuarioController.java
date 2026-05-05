package com.miempresa.usuarios.controller;

import com.miempresa.usuarios.model.Usuario;
import com.miempresa.usuarios.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controlador REST
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
package com.miempresa.usuarios.service;

import com.miempresa.usuarios.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// Lógica del sistema
@Service
public class UsuarioService {

    private List<Usuario> lista = new ArrayList<>();

    public Usuario guardar(Usuario usuario) {
        lista.add(usuario);
        return usuario;
    }

    public List<Usuario> listar() {
        return lista;
    }

    public void eliminar(Long id) {
        lista.removeIf(u -> u.getId().equals(id));
    }
}
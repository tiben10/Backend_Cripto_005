package com.cripto005.demo.controller;


import java.util.List;

import com.cripto005.demo.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cripto005.demo.service.UsuarioService;


@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    // Listar
    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    // Obtener por ID
    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    // Guardar
    @PostMapping
    public Usuario guardar(@RequestBody Usuario usuario) {
        return service.guardar(usuario);
    }

    // Actualizar
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        usuario.setCodiUsua(id);
        return service.guardar(usuario);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    // Login
    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario usuario) {
        return service.login(usuario.getLogiUsua(), usuario.getPassUsua());
    }
}
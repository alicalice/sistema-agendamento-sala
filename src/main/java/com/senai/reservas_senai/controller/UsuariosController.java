package com.senai.reservas_senai.controller;

import com.senai.reservas_senai.model.Usuario;
import com.senai.reservas_senai.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuariosController {

    private UsuarioRepository repository;

    public Usuario salvar(@RequestBody Usuario usuario){
        return repository.save(usuario);
    }
    public List<Usuario> listar(){
        return repository.findAll();
    }

}

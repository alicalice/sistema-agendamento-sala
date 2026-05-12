package com.senai.reservas_senai.controller;


import com.senai.reservas_senai.model.Sala;
import com.senai.reservas_senai.repository.SalaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/sala")
@CrossOrigin("*")
public class SalaController {
    private SalaRepository repository;

    public Sala salvar(@RequestBody Sala sala){
        return repository.save(sala);
    }

    public List<Sala> listar(){
        return repository.findAll();
    }
}

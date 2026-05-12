package com.senai.reservas_senai.model;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Data
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;

    private String nome;


}

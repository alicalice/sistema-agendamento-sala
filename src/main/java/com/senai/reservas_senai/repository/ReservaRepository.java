package com.senai.reservas_senai.repository;

import com.senai.reservas_senai.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

}

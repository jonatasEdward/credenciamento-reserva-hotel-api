package com.senai.jonatas.gerenciamentoreservahotel.repository;

import com.senai.jonatas.gerenciamentoreservahotel.entity.Reserva;
import com.senai.jonatas.gerenciamentoreservahotel.entity.Status;
import com.senai.jonatas.gerenciamentoreservahotel.entity.TipoQuarto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

//    List<Reserva> findByTipoquarto(TipoQuarto tipoquarto);
//
//    List<Reserva> findByStatus(Status status);
//
//    List<Reserva> findByCheckin(LocalDate checkin);
//
//    List<Reserva> findByCheckinBetween(LocalDate dataInicio, LocalDate dataFim);
//
//    List<Reserva> findByNomeHospedeContainingIgnoreCaseOrEmailHospedeContainingIgnoreCase(String nome, String email);

}

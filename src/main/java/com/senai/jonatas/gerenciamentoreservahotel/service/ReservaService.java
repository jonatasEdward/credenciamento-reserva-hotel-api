package com.senai.jonatas.gerenciamentoreservahotel.service;

import com.senai.jonatas.gerenciamentoreservahotel.entity.DetalhesEstadia;
import com.senai.jonatas.gerenciamentoreservahotel.entity.Reserva;
import com.senai.jonatas.gerenciamentoreservahotel.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository repository;

    public List<Reserva> findAll() {
        return repository.findAll();
    }

    public Reserva findById(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva não encontrada!"));
    }

    public Reserva salvar(Reserva reserva) {
        DetalhesEstadia det = reserva.getDetalhe();

        reserva.setDetalhe(null);
        var r = repository.save(reserva);
        det.setReserva(r);
        r.setDetalhe(det);
        return repository.save(reserva);
    }

    public Reserva alterar(Reserva reserva) {
        if (reserva.getId() == null || !repository.existsById(reserva.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reserva não encontrada!");
        }
        return repository.save(reserva);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }


}

package com.senai.jonatas.gerenciamentoreservahotel.controller;

import com.senai.jonatas.gerenciamentoreservahotel.entity.Reserva;
import com.senai.jonatas.gerenciamentoreservahotel.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservaService service;

    @GetMapping
    public List<Reserva> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Reserva findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Reserva salvar(@RequestBody Reserva reserva) {
        return service.salvar(reserva);
    }

    @PutMapping
    public Reserva atualizar(@RequestBody Reserva reserva) {
        return service.alterar(reserva);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }

    /*GET	/api/reservas/status/{status}	Filtra por status
GET	/api/reservas/tipo/{tipoQuarto}	Filtra por tipo de quarto
GET	/api/reservas/hoje	Reservas com check-in previsto para hoje
GET	/api/reservas/proximas?dias=7	Reservas com entrada nos próximos N dias
GET	/api/reservas/buscar?termo=silva	Busca por nome ou e-mail do hóspede (LIKE)
GET	/api/reservas/em-hospedagem	Lista reservas com status EM_HOSPEDAGEM
PATCH	/api/reservas/{id}/confirmar	PENDENTE → CONFIRMADA
PATCH	/api/reservas/{id}/checkin	CONFIRMADA → EM_HOSPEDAGEM + dataCheckIn
PATCH	/api/reservas/{id}/checkout	EM_HOSPEDAGEM → CONCLUIDA + dataCheckOut
PATCH	/api/reservas/{id}/cancelar	PENDENTE/CONFIRMADA → CANCELADA
PATCH	/api/reservas/{id}/tipo/{tipoQuarto}	Altera o tipo do quarto
*/


}

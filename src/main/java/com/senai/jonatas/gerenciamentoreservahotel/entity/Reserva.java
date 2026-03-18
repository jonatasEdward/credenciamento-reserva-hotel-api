package com.senai.jonatas.gerenciamentoreservahotel.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "TB_RESERVA")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    @NotBlank
    @Size(min = 3, max = 100)
    private String nomeHospede;

    @Column
    @NotBlank
    @Email
    private String emailHospede;

    @Column
    @Size(max=20)
    private String telefonHospede;

    @Column
    @NotNull
    private LocalDate dataEntrada;

    @Column
    @NotNull
    private LocalDate dataSaida;

    @Column
    private LocalDateTime dataCheckIn;

    @Column
    private LocalDateTime dataCheckOut;

    @Column
    private LocalDateTime dataCriacao;

    @Column
    @NotNull
    @Enumerated(EnumType.STRING)
    private TipoQuarto tipoquarto;

    @Column
    @NotNull
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column
    @Size(max=500)
    private String observacoes;

    @OneToOne(mappedBy = "reserva", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private DetalhesEstadia detalhe;

    public Reserva() {
    }

    public Reserva(Long id, String nomeHospede, String emailHospede, String telefonHospede, LocalDate dataEntrada, LocalDate dataSaida, LocalDateTime dataCheckIn, LocalDateTime dataCheckOut, LocalDateTime dataCriacao, TipoQuarto tipoquarto, Status status, String observacoes, DetalhesEstadia detalhesEstadia) {
        this.id = id;
        this.nomeHospede = nomeHospede;
        this.emailHospede = emailHospede;
        this.telefonHospede = telefonHospede;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.dataCriacao = dataCriacao;
        this.tipoquarto = tipoquarto;
        this.status = status;
        this.observacoes = observacoes;
        this.detalhe = detalhesEstadia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }

    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }

    public String getEmailHospede() {
        return emailHospede;
    }

    public void setEmailHospede(String emailHospede) {
        this.emailHospede = emailHospede;
    }

    public String getTelefonHospede() {
        return telefonHospede;
    }

    public void setTelefonHospede(String telefonHospede) {
        this.telefonHospede = telefonHospede;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataCheckIn() {
        return dataCheckIn;
    }

    public void setDataCheckIn(LocalDateTime dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
    }

    public LocalDateTime getDataCheckOut() {
        return dataCheckOut;
    }

    public void setDataCheckOut(LocalDateTime dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public TipoQuarto getTipoquarto() {
        return tipoquarto;
    }

    public void setTipoquarto(TipoQuarto tipoquarto) {
        this.tipoquarto = tipoquarto;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public DetalhesEstadia getDetalhe() {
        return detalhe;
    }

    public void setDetalhe(DetalhesEstadia detalhesEstadia) {
        this.detalhe = detalhesEstadia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reserva reserva = (Reserva) o;
        return Objects.equals(id, reserva.id) && Objects.equals(nomeHospede, reserva.nomeHospede) && Objects.equals(emailHospede, reserva.emailHospede) && Objects.equals(telefonHospede, reserva.telefonHospede) && Objects.equals(dataEntrada, reserva.dataEntrada) && Objects.equals(dataSaida, reserva.dataSaida) && Objects.equals(dataCheckIn, reserva.dataCheckIn) && Objects.equals(dataCheckOut, reserva.dataCheckOut) && Objects.equals(dataCriacao, reserva.dataCriacao) && tipoquarto == reserva.tipoquarto && status == reserva.status && Objects.equals(observacoes, reserva.observacoes) && Objects.equals(detalhe, reserva.detalhe);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomeHospede, emailHospede, telefonHospede, dataEntrada, dataSaida, dataCheckIn, dataCheckOut, dataCriacao, tipoquarto, status, observacoes, detalhe);
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "id=" + id +
                ", nomeHospede='" + nomeHospede + '\'' +
                ", emailHospede='" + emailHospede + '\'' +
                ", telefonHospede='" + telefonHospede + '\'' +
                ", dataEntrada=" + dataEntrada +
                ", dataSaida=" + dataSaida +
                ", dataCheckIn=" + dataCheckIn +
                ", dataCheckOut=" + dataCheckOut +
                ", dataCriacao=" + dataCriacao +
                ", tipoquarto=" + tipoquarto +
                ", status=" + status +
                ", observacoes='" + observacoes + '\'' +
                ", detalhesEstadia=" + detalhe +
                '}';
    }

}

package com.senai.ProjetoAplicadoIII.dto;

import com.senai.ProjetoAplicadoIII.StatusConsulta;
import com.senai.ProjetoAplicadoIII.models.PacienteModel;
import com.senai.ProjetoAplicadoIII.models.UsuarioModel;
import jakarta.persistence.Column;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public class ConsultaDto {

    private long consultaId;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate consultaData;

    private LocalTime consultaHora;

    private String consultaObservacoes;

    private PacienteModel pacienteId;

    private UsuarioModel usuarioId;

    private StatusConsulta status;

    private String registroClinico;

    private long tela;

    public long getConsultaId() {
        return consultaId;
    }

    public void setConsultaId(long consultaId) {
        this.consultaId = consultaId;
    }

    public LocalDate getConsultaData() {
        return consultaData;
    }

    public void setConsultaData(LocalDate consultaData) {
        this.consultaData = consultaData;
    }

    public LocalTime getConsultaHora() {
        return consultaHora;
    }

    public void setConsultaHora(LocalTime consultaHora) {
        this.consultaHora = consultaHora;
    }

    public String getConsultaObservacoes() {
        return consultaObservacoes;
    }

    public void setConsultaObservacoes(String consultaObservacoes) {
        this.consultaObservacoes = consultaObservacoes;
    }

    public PacienteModel getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(PacienteModel pacienteId) {
        this.pacienteId = pacienteId;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public void setStatus(StatusConsulta status) {
        this.status = status;
    }

    public String getRegistroClinico() {
        return registroClinico;
    }

    public void setRegistroClinico(String registroClinico) {
        this.registroClinico = registroClinico;
    }

    public UsuarioModel getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(UsuarioModel usuarioId) {
        this.usuarioId = usuarioId;
    }

    public long getTela() {
        return tela;
    }

    public void setTela(long tela) {
        this.tela = tela;
    }

    public ConsultaDto() {}

}
package com.senai.ProjetoAplicadoIII.models;

import com.senai.ProjetoAplicadoIII.StatusConsulta;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "Consulta")
public class ConsultaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long consultaId;

    @Column(nullable = false)
    private LocalDate consultaData;

    @Column(nullable = false)
    private LocalTime consultaHora;

    @Column
    private String consultaObservacoes;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private PacienteModel pacienteId;

    // Na sua entidade ConsultaModel
    @ManyToOne()
    @JoinColumn(name = "usuario_id")
    private UsuarioModel usuarioId;

    @Enumerated(EnumType.STRING) // <--- Esta anotação diz ao JPA para salvar o NOME do ENUM (e.g., "AGENDADA")
    @Column(nullable = false)
    private StatusConsulta status; // <--- O tipo de dado agora é o Enum

    @Column(columnDefinition = "TEXT")
    private String registroClinico;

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

    public ConsultaModel() {}

}
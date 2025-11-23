package com.senai.ProjetoAplicadoIII.models;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Paciente")
public class PacienteModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pacienteId;

    @Column(nullable = false)
    private String pacienteNome;

    @Column(unique = true, nullable = false)
    private String pacienteCPF;

    @Column(nullable = false)
    private LocalDate pacienteDataNasc;

    @Column(nullable = false)
    private String pacienteTelefone;

    @Column
    private String pacienteEmail;

    @Column
    private String pacienteRG;

    @Column
    private String pacienteRua;

    @Column
    private String pacienteNumero;

    @Column
    private String pacienteBairro;

    @Column
    private String pacienteCidade;

    @Column
    private String pacienteCEP;

    @Column(columnDefinition = "TEXT")
    private String historicoMedico;

    @Column(nullable = false)
    private LocalDateTime dataCadastro;

    @OneToMany(mappedBy = "pacienteId", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConsultaModel> consultas = new ArrayList<>();

    public long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public String getPacienteNome() {
        return pacienteNome;
    }

    public void setPacienteNome(String pacienteNome) {
        this.pacienteNome = pacienteNome;
    }

    public String getPacienteCPF() {
        return pacienteCPF;
    }

    public void setPacienteCPF(String pacienteCPF) {
        this.pacienteCPF = pacienteCPF;
    }

    public LocalDate getPacienteDataNasc() {
        return pacienteDataNasc;
    }

    public void setPacienteDataNasc(LocalDate pacienteDataNasc) {
        this.pacienteDataNasc = pacienteDataNasc;
    }

    public String getPacienteTelefone() {
        return pacienteTelefone;
    }

    public void setPacienteTelefone(String pacienteTelefone) {
        this.pacienteTelefone = pacienteTelefone;
    }

    public List<ConsultaModel> getConsultas() {
        return consultas;
    }

    public void setConsultas(List<ConsultaModel> consultas) {
        this.consultas = consultas;
    }

    public String getPacienteEmail() {
        return pacienteEmail;
    }

    public void setPacienteEmail(String pacienteEmail) {
        this.pacienteEmail = pacienteEmail;
    }

    public String getHistoricoMedico() {
        return historicoMedico;
    }

    public void setHistoricoMedico(String historicoMedico) {
        this.historicoMedico = historicoMedico;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getPacienteRG() {
        return pacienteRG;
    }

    public void setPacienteRG(String pacienteRG) {
        this.pacienteRG = pacienteRG;
    }

    public String getPacienteRua() {
        return pacienteRua;
    }

    public void setPacienteRua(String pacienteRua) {
        this.pacienteRua = pacienteRua;
    }

    public String getPacienteNumero() {
        return pacienteNumero;
    }

    public void setPacienteNumero(String pacienteNumero) {
        this.pacienteNumero = pacienteNumero;
    }

    public String getPacienteBairro() {
        return pacienteBairro;
    }

    public void setPacienteBairro(String pacienteBairro) {
        this.pacienteBairro = pacienteBairro;
    }

    public String getPacienteCidade() {
        return pacienteCidade;
    }

    public void setPacienteCidadeEstado(String pacienteCidade) {
        this.pacienteCidade = pacienteCidade;
    }

    public String getPacienteCEP() {
        return pacienteCEP;
    }

    public void setPacienteCEP(String pacienteCEP) {
        this.pacienteCEP = pacienteCEP;
    }

    public PacienteModel() {}

}
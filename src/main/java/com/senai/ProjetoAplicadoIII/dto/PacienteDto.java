package com.senai.ProjetoAplicadoIII.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PacienteDto {

    private long pacienteId;

    private String pacienteNome;

    private String pacienteCPF;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate pacienteDataNasc;

    private String pacienteTelefone;

    private String pacienteEmail;

    private String historicoMedico;

    private LocalDateTime dataCadastro;

    private String pacienteRG;

    private String pacienteRua;

    private String pacienteNumero;

    private String pacienteBairro;

    private String pacienteCidade;

    private String pacienteCEP;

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

    public void setPacienteCidade(String pacienteCidade) {
        this.pacienteCidade = pacienteCidade;
    }

    public String getPacienteCEP() {
        return pacienteCEP;
    }

    public void setPacienteCEP(String pacienteCEP) {
        this.pacienteCEP = pacienteCEP;
    }

    public PacienteDto() {

    }

}
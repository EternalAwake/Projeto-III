package com.senai.ProjetoAplicadoIII.dto;

public class DashboardDto {

    private long totalConsultasHoje;
    private long consultasPendentes;
    private long consultasConcluidas;


    public DashboardDto() {}

    public DashboardDto(long totalConsultasHoje, long consultasPendentes, long consultasConcluidas) {
        this.totalConsultasHoje = totalConsultasHoje;
        this.consultasPendentes = consultasPendentes;
        this.consultasConcluidas = consultasConcluidas;
    }

    public long getTotalConsultasHoje() {
        return totalConsultasHoje;
    }

    public void setTotalConsultasHoje(long totalConsultasHoje) {
        this.totalConsultasHoje = totalConsultasHoje;
    }

    public long getConsultasPendentes() {
        return consultasPendentes;
    }

    public void setConsultasPendentes(long consultasPendentes) {
        this.consultasPendentes = consultasPendentes;
    }

    public long getConsultasConcluidas() {
        return consultasConcluidas;
    }

    public void setConsultasConcluidas(long consultasConcluidas) {
        this.consultasConcluidas = consultasConcluidas;
    }
}
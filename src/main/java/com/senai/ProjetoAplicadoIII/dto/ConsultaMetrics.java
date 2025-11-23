package com.senai.ProjetoAplicadoIII.dto;

public class ConsultaMetrics {
    private final long totalHoje;
    private final long emAndamento;
    private final long concluidas;

    public ConsultaMetrics(long totalHoje, long emAndamento, long concluidas) {
        this.totalHoje = totalHoje;
        this.emAndamento = emAndamento;
        this.concluidas = concluidas;
    }

    public long getTotalHoje() { return totalHoje; }
    public long getEmAndamento() { return emAndamento; }
    public long getConcluidas() { return concluidas; }
}
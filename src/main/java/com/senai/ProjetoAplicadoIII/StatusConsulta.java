package com.senai.ProjetoAplicadoIII;

public enum StatusConsulta {
    AGENDADA("Agendada"),
    CONCLUIDA("Concluída"),
    FALTOU("Faltou"),
    CONFIRMADA("Confirmada"),
    AGUARDANDO("Aguardando"),
    EM_ATENDIMENTO("Em Atendimento");

    private final String descricao;

    StatusConsulta(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    // Método que você pode estar usando para salvar no banco ou exibir como String:
    @Override
    public String toString() {
        return this.descricao;
    }
}
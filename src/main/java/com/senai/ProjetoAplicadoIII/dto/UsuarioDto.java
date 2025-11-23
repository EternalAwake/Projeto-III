package com.senai.ProjetoAplicadoIII.dto;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public class UsuarioDto {

    private long usuarioId;

    private String usuarioNome;

    private String usuarioSenha;

    private String usuarioPapel;

    private String usuarioEmail;

    private boolean ativo;

    private LocalDateTime dataCriacao;

    private LocalDateTime ultimoAcesso;

    public long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public String getUsuarioSenha() {
        return usuarioSenha;
    }

    public void setUsuarioSenha(String usuarioSenha) {
        this.usuarioSenha = usuarioSenha;
    }

    public String getUsuarioPapel() {
        return usuarioPapel;
    }

    public void setUsuarioPapel(String usuarioPapel) {
        this.usuarioPapel = usuarioPapel;
    }

    public String getUsuarioEmail() {
        return usuarioEmail;
    }

    public void setUsuarioEmail(String usuarioEmail) {
        this.usuarioEmail = usuarioEmail;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getUltimoAcesso() {
        return ultimoAcesso;
    }

    public void setUltimoAcesso(LocalDateTime ultimoAcesso) {
        this.ultimoAcesso = ultimoAcesso;
    }

    public UsuarioDto() {}

}

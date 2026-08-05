package com.matheusperucci.payment_api.dto;

public class PagamentoResponse {

    private String mensagem;

    public PagamentoResponse() {
    }

    public PagamentoResponse(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
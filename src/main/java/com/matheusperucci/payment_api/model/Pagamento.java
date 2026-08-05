package com.matheusperucci.payment_api.model;

public class Pagamento {

    private String cliente;
    private Double valor;
    private String tipo;

    public Pagamento() {
    }

    public Pagamento(String cliente, Double valor, String tipo) {
        this.cliente = cliente;
        this.valor = valor;
        this.tipo = tipo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
package com.matheusperucci.payment_api.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.matheusperucci.payment_api.strategy.*;

@Component
public class PagamentoFactory {

    @Autowired
    private PixStrategy pix;

    @Autowired
    private CartaoStrategy cartao;

    @Autowired
    private BoletoStrategy boleto;

    public PagamentoStrategy criar(String tipo) {

        switch (tipo.toUpperCase()) {

            case "PIX":
                return pix;

            case "CARTAO":
                return cartao;

            case "BOLETO":
                return boleto;

            default:
                throw new RuntimeException("Forma de pagamento inválida.");

        }

    }

}
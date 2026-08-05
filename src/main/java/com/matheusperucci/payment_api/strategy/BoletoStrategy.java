package com.matheusperucci.payment_api.strategy;

import org.springframework.stereotype.Component;
import com.matheusperucci.payment_api.model.Pagamento;

@Component
public class BoletoStrategy implements PagamentoStrategy {

    @Override
    public String pagar(Pagamento pagamento) {

        return "Boleto de R$ "
                + pagamento.getValor()
                + " gerado.";

    }

}
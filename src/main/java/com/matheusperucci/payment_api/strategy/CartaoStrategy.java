package com.matheusperucci.payment_api.strategy;

import org.springframework.stereotype.Component;
import com.matheusperucci.payment_api.model.Pagamento;

@Component
public class CartaoStrategy implements PagamentoStrategy {

    @Override
    public String pagar(Pagamento pagamento) {

        return "Pagamento de R$ "
                + pagamento.getValor()
                + " realizado com Cartão.";

    }

}
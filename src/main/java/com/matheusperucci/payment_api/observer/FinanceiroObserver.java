package com.matheusperucci.payment_api.observer;

import org.springframework.stereotype.Component;
import com.matheusperucci.payment_api.model.Pagamento;

@Component
public class FinanceiroObserver implements PagamentoObserver {

    @Override
    public void atualizar(Pagamento pagamento) {

        System.out.println("Financeiro registrou o pagamento.");

    }

}
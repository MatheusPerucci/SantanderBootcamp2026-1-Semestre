package com.matheusperucci.payment_api.observer;

import org.springframework.stereotype.Component;
import com.matheusperucci.payment_api.model.Pagamento;

@Component
public class ClienteObserver implements PagamentoObserver {

    @Override
    public void atualizar(Pagamento pagamento) {

        System.out.println("Cliente " +
                pagamento.getCliente() +
                " notificado.");

    }

}

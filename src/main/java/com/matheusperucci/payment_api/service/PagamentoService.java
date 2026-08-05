package com.matheusperucci.payment_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.matheusperucci.payment_api.factory.PagamentoFactory;
import com.matheusperucci.payment_api.model.Pagamento;
import com.matheusperucci.payment_api.observer.PagamentoObserver;
import com.matheusperucci.payment_api.strategy.PagamentoStrategy;

@Service
public class PagamentoService {

    @Autowired
    private PagamentoFactory factory;

    @Autowired
    private List<PagamentoObserver> observers;

    public String processar(Pagamento pagamento) {

        PagamentoStrategy strategy =
                factory.criar(pagamento.getTipo());

        String mensagem = strategy.pagar(pagamento);

        for (PagamentoObserver observer : observers) {
            observer.atualizar(pagamento);
        }

        return mensagem;
    }

}
package com.matheusperucci.payment_api.observer;

import com.matheusperucci.payment_api.model.Pagamento;

public interface PagamentoObserver {

    void atualizar(Pagamento pagamento);

}
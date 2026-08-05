package com.matheusperucci.payment_api.strategy;

import com.matheusperucci.payment_api.model.Pagamento;

public interface PagamentoStrategy {

    String pagar(Pagamento pagamento);

}
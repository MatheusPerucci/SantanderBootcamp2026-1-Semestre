package com.matheusperucci.payment_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.matheusperucci.payment_api.dto.PagamentoRequest;
import com.matheusperucci.payment_api.dto.PagamentoResponse;
import com.matheusperucci.payment_api.model.Pagamento;
import com.matheusperucci.payment_api.service.PagamentoService;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService service;

    @PostMapping
    public PagamentoResponse pagar(
            @RequestBody PagamentoRequest request) {

        Pagamento pagamento = new Pagamento(
                request.getCliente(),
                request.getValor(),
                request.getTipo());

        String resposta = service.processar(pagamento);

        return new PagamentoResponse(resposta);

    }

}

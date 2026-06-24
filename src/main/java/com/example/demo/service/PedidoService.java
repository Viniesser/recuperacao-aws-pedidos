package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PagamentoAprovadoEvent;

@Service
public class PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    public void processarPedido(PagamentoAprovadoEvent evento) {
        String idPedido = evento.getDados().getPedidoId();
        Double valorOriginal = evento.getDados().getValorPago();

        log.info("NOVO EVENTO: Pedido {} recebido com o valor de R$ {}", idPedido, valorOriginal);

        if (valorOriginal > 1000.0) {
            Double valorComDesconto = valorOriginal * 0.90;
            log.info("Pedido {} processado com desconto aplicado. Valor original: R$ {} | Valor com Desconto: R$ {}", idPedido, valorOriginal, valorComDesconto);
        } else {
            log.info("Pedido {} processado sem desconto. Valor final mantido: R$ {}", idPedido, valorOriginal);
        }
    }
}
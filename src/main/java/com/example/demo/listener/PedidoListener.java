package com.example.demo.listener;

import org.springframework.stereotype.Component;

import com.example.demo.dto.PagamentoAprovadoEvent;
import com.example.demo.service.PedidoService;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class PedidoListener {

    private final PedidoService pedidoService;

    public PedidoListener(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @SqsListener("${queue.order-events}")
    public void escutarFila(PagamentoAprovadoEvent evento) {
        pedidoService.processarPedido(evento);
    }
}
package com.ejemplo.persona_cliente_service.rabbitmq;

import com.ejemplo.persona_cliente_service.personacliente.entity.Cliente;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class ClienteProducer {
    private final RabbitTemplate rabbitTemplate;

    public ClienteProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarClienteCreado(Cliente cliente) {
        rabbitTemplate.convertAndSend("clienteExchange", "cliente.creado", cliente);
    }
}

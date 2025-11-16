package com.ejemplo.persona_cliente_service.messaging;

import com.ejemplo.persona_cliente_service.personacliente.entity.Cliente;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ClienteListener {
    @RabbitListener(queues = "clienteQueue")
    public void recibirClienteCreado(Cliente cliente) {
        System.out.println("Cliente recibido: " + cliente.getNombre());
    }

}

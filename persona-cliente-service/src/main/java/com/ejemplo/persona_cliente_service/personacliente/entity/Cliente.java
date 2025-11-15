package com.ejemplo.persona_cliente_service.personacliente.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.persistence.Column;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
public class Cliente extends Persona {

    @Column(unique = true, nullable = false)
    private String clienteId;
    private String contrasena;
    private Boolean estado;
}

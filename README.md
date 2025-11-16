Proyecto Microservicios - Persona/Cliente y Cuenta/Movimientos
Descripción

Este proyecto implementa una arquitectura de microservicios para la gestión de clientes y cuentas bancarias, con funcionalidades para registrar movimientos, reportes y comunicación asíncrona entre microservicios.
Tecnologías utilizadas

    Java 21
    Spring Boot 3.1.2
    Spring Data JPA
    Spring Web
    Spring AMQP (RabbitMQ) / Kafka para comunicación asíncrona
    Lombok
    PostgreSQL (o H2 para pruebas locales)
    Docker y Docker Compose
    JUnit 5 y Mockito para pruebas

Estructura del proyecto

    personacliente-service: Microservicio para gestión de personas y clientes
    cuenta-movimientos-service: Microservicio para gestión de cuentas y movimientos
    Comunicación asíncrona mediante RabbitMQ/Kafka para sincronización entre servicios

Configuración y despliegue
Prerrequisitos

    Java 21 instalado
    Docker y Docker Compose instalados
    Git instalado

Postman 
En la carpeta RAiz esta la coleccion de postman
llamada Microservicios Banco.postman_collection.json

package com.example.msvc_sms.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SmsConsumer {

    @RabbitListener(queues = "${sms.queue.name}")
    public void recibirMensaje(String mensaje) {
        log.info("Mensaje recibido en SMS: " + mensaje);
    }
}
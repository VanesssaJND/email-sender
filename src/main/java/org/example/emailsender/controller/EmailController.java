package org.example.emailsender.controller;

import org.example.emailsender.config.RabbitConfig;
import org.example.emailsender.model.EmailRequest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@RestController
@RequestMapping("/api/emails")
public class EmailController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/send")
    public void sendEmail(@RequestBody EmailRequest emailRequest) {
        rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, emailRequest);
    }
}


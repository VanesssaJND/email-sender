package org.example.emailsender.consumer;

import org.example.emailsender.config.RabbitConfig;
import org.example.emailsender.model.EmailRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;



@Component
public class EmailConsumer {

    private static final Logger log = LoggerFactory.getLogger(EmailConsumer.class);

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void processEmail(EmailRequest email) {
        log.info("Procesando email para: {}", email.getTo());
        log.info("Asunto: {}", email.getSubject());

        // Simula procesamiento
        try {
            Thread.sleep(2000); // Simula envío de email
            log.info("Email enviado exitosamente!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

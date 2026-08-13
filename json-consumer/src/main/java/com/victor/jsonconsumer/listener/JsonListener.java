package com.victor.jsonconsumer.listener;


import com.victor.jsonconsumer.model.Payment;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import static java.lang.Thread.sleep;

@Log4j2
@Component
public class JsonListener {

    @SneakyThrows
    @KafkaListener(topics = "payment-topic", groupId = "create-group", containerFactory = "JsonContainerFactory")
    public void antiFraud(@Payload Payment payment) {
        log.info("Pagamento recebido {}", payment);
        sleep(3000);
        log.info("Validando fraude ...");
        sleep(3000);
        log.info("Compra aprovada ...");
        sleep(3000);
    }

    @SneakyThrows
    @KafkaListener(topics = "payment-topic", groupId = "pdf-group", containerFactory = "JsonContainerFactory")
    public void pdfGenerator(@Payload Payment payment) {
        sleep(3000);
        log.info("Gerando PDF do produto de id {} ...", payment.getId());
        sleep(3000);
    }

    @SneakyThrows
    @KafkaListener(topics = "payment-topic", groupId = "email-group", containerFactory = "JsonContainerFactory")
    public void sendEmail() {
        sleep(3000);
        log.info("Enviando email de confirmação ...");
    }

}

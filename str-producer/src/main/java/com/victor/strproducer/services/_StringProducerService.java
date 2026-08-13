package com.victor.strproducer.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Log4j2
@RequiredArgsConstructor
//@Service
public class _StringProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void seedMessage(String message) {
        log.info("Send message {}", message);
        kafkaTemplate.send("str-topic", message)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Error send message", ex);
                    } else {
                        log.info("Send message with success {}", message);
                        log.info("Partition {}, Offset {}",
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}

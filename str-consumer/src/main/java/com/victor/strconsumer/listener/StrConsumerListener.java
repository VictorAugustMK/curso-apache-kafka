package com.victor.strconsumer.listener;

import com.victor.strconsumer.custom.StrConsumerCustomListener;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Log4j2
@Component
public class StrConsumerListener {

    @SneakyThrows
    @StrConsumerCustomListener(groupId = "create-group")
    public void create(String message) {
        log.info("CREATE ::: Receive message {}", message);
        throw new IllegalAccessException("EXCEPTION ...");
    }

    @StrConsumerCustomListener(groupId = "log-group")
    public void log(String message) {
        log.info("LOG ::: Receive message {}", message);
    }

    @KafkaListener(topics = "str-topic", groupId = "group-2", containerFactory = "validaMessageContainerFactory")
    public void history(String message) {
        log.info("HISTORY ::: Receive message {}", message);
    }
}
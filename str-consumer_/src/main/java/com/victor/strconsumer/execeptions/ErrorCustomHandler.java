package com.victor.strconsumer.execeptions;


import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.listener.KafkaListenerErrorHandler;
import org.springframework.kafka.listener.ListenerExecutionFailedException;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class ErrorCustomHandler implements KafkaListenerErrorHandler {

    @Override
    public Object handleError(final Message<?> message, final ListenerExecutionFailedException exception) {

        log.error("EXEPETION_HANDLER ::: Erro capturado: {}", exception.getMessage(), exception);
        log.info("Payload ::: {}", message.getPayload());
        return null;
    }

//    @Override
//    public Object handleError(final Message<?> message, final ListenerExecutionFailedException exception, @Nullable final Consumer<?, ?> consumer) {
//        return KafkaListenerErrorHandler.super.handleError(message, exception, consumer);
//    }
//
//    @Override
//    public @Nullable Object handleError(final Message<?> message, final ListenerExecutionFailedException exception, @Nullable final Consumer<?, ?> consumer, @Nullable final Acknowledgment ack) {
//        return KafkaListenerErrorHandler.super.handleError(message, exception, consumer, ack);
//    }
}

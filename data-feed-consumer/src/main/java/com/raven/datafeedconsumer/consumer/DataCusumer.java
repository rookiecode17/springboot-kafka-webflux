package com.raven.datafeedconsumer.consumer;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DataCusumer {

    @KafkaListener(topics = "data-stream", groupId = "group")
    public void consume(String message) {
        log.info("consume: {}", message.toString());

    }
}

package com.example.tradecapture.simulator.producer;

import java.util.concurrent.CompletableFuture;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendToKafka(String key, String request) {
        CompletableFuture<SendResult<String, String>> future = 
                    kafkaTemplate.send("trade.failure.events", key, request);

        future.whenComplete((result, exception) -> {
 
            if (exception != null) {
                System.out.println("Publishing failed: " + exception.getMessage());
            } else {
                System.out.println("Published successfully: " + key);
            }
        });
    }

}

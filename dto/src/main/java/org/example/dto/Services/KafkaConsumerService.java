package org.example.dto.Services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "foods",groupId = "my-group")
    public void consume(String message){
        System.out.println("Message received :" +message);
    }
}

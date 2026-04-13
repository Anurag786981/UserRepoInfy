package org.example.dto.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    KafkaTemplate<String,String> kafkaTemplate;

    //Topic what we have created in confulent
    private static final String TOPIC = "foods";

    public void sendMessage(String message){
        kafkaTemplate.send(TOPIC,message);
        System.out.println("Message sent: " + message);
    }

}

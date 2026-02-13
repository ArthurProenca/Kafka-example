package dev.friday.kafkaexample.consumers;

import dev.friday.kafkaexample.dtos.CepDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CepLogConsumer {

    @Value("${app.kafka.topic.principal}")
    private String principalTopic;

    @KafkaListener(topics = "${app.kafka.topic.principal}")
    public void consumePrincipalTopic(CepDTO cepDTO, Acknowledgment ack) {
        try {
            log.info("Consuming topic {}", principalTopic);
            if(cepDTO.cep() == null) {
                throw new RuntimeException("Invalid cep info");
            }
            ack.acknowledge();
            log.info("Topic {} consumed", principalTopic);
        } catch (RuntimeException e) {
            log.error("Error at consuming topic {}, reason: {}", principalTopic, e.getLocalizedMessage());
            throw e;
        }
    }

}

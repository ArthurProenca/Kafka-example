package dev.friday.kafkaexample.producers;

import dev.friday.kafkaexample.dtos.CepDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CepLogProducer {

    private final KafkaTemplate<String, CepDTO> kafkaTemplate;

    @Value("${app.kafka.topic.principal}")
    private String topic;

    public void produce(CepDTO cepDTO) {
        kafkaTemplate.send(topic, cepDTO.cep(), cepDTO)
                .whenComplete((topic, throwable) -> {
                    if(throwable != null) {
                        log.error("Error at produce event on topic: {}, reason: {}", topic, throwable.getMessage());
                    } else {
                        log.info("Message produced on topic {}", topic);
                    }
                });

    }
}

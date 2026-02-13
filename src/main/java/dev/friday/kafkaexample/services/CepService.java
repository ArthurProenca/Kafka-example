package dev.friday.kafkaexample.services;

import dev.friday.kafkaexample.clients.ViaCepClient;
import dev.friday.kafkaexample.dtos.CepDTO;
import dev.friday.kafkaexample.producers.CepLogProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CepService {

    private final ViaCepClient viaCepClient;

    private final CepLogProducer cepLogProducer;

    public CepDTO getCepInfo(String cep) {
        CepDTO cepDTO = viaCepClient.getCepInfo(cep);
        cepLogProducer.produce(cepDTO);

        return cepDTO;
    }
}

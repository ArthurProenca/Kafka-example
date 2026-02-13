package dev.friday.kafkaexample.clients;

import dev.friday.kafkaexample.dtos.CepDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "via-cep-client", url = "https://viacep.com.br")
public interface ViaCepClient {

    @GetMapping("/ws/{cep}/json")
    CepDTO getCepInfo(@PathVariable String cep);
}

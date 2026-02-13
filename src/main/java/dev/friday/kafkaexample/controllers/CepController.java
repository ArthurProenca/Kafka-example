package dev.friday.kafkaexample.controllers;

import dev.friday.kafkaexample.dtos.CepDTO;
import dev.friday.kafkaexample.services.CepService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CepController {

    private final CepService cepService;

    @GetMapping("/api/v1/{cep}")
    public ResponseEntity<CepDTO> getCepInfo(@PathVariable String cep) {
        return ResponseEntity.ok(cepService.getCepInfo(cep));
    }
}

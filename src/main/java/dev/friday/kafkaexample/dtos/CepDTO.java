package dev.friday.kafkaexample.dtos;

public record CepDTO(
        String cep,
        String logradouro,
        String ibge
) {
}

package com.developer.EventClean.infrastructure.dto;

import java.time.LocalDate;

public record EventNotIdDTO(String titulo, String descricao, LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local) {
}

package com.developer.EventClean.infrastructure.dto;

import java.time.LocalDate;

public record EventDTO(Integer id, String titulo, String descricao, LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local) {
}

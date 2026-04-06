package com.developer.EventClean.infrastructure.dto;

import com.developer.EventClean.core.enums.TypeEvent;

import java.time.LocalDate;

public record EventDTO(Integer id, String titulo, String descricao, String identificador,LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local, TypeEvent tipo) {
}

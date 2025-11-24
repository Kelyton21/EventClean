package com.developer.EventClean.core.entities.Event;

import java.time.LocalDate;

public record EventDTO(Integer id, String titulo, String descricao, LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local) {
}

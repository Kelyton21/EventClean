package com.developer.EventClean.core.dto;
import com.developer.EventClean.core.enums.TypeEvent;
import java.time.LocalDate;

public record EventResponse(Integer id, String titulo, String descricao, LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local, TypeEvent tipo) {

}

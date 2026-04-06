package com.developer.EventClean.infrastructure.mapper;

import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.dto.EventNotIdDTO;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {
    public static Event toEvent(EventNotIdDTO dto){
        Event event = new Event();
        event.setTitulo(dto.titulo());
        event.setCapacidade(dto.capacidade());
        event.setIdentificador(dto.identificador());
        event.setDataInicio(dto.dataInicio());
        event.setDateFim(dto.dateFim());
        event.setDescricao(dto.descricao());
        event.setLocal(dto.local());
        event.setTipo(dto.tipo());

        return event;
    }
    public static EventDTO toDto(Event event){
        return new EventDTO(
                event.getId(),
                event.getTitulo(),
                event.getDescricao(),
                event.getIdentificador(),
                event.getDataInicio(),
                event.getDateFim(),
                event.getCapacidade(),
                event.getLocal(),
                event.getTipo()
        );
    }
}

package com.developer.EventClean.infrastructure.mapper;

import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.dto.EventResponse;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.persistence.EventEntity;
import org.springframework.stereotype.Component;

@Component
public class EventEntityMapper {

    public static Event toEvent(EventEntity eventEntity){
        return new Event(
                eventEntity.getId(),
                eventEntity.getTitulo(),
                eventEntity.getDescricao(),
                eventEntity.getIdentificador(),
                eventEntity.getDataInicio(),
                eventEntity.getDateFim(),
                eventEntity.getCapacidade(),
                eventEntity.getLocal(),
                eventEntity.getTipo()
        );
    }
    public static EventEntity toEventEntity(Event event){
        return new EventEntity(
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
    public static EventDTO EventEntitytoDto (EventEntity event){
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

package com.developer.EventClean.infrastructure.gateway;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.dto.EventResponse;
import com.developer.EventClean.core.gateway.EventGateway;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.exception.EventIdentificandoException;
import com.developer.EventClean.infrastructure.mapper.EventEntityMapper;
import com.developer.EventClean.infrastructure.mapper.EventMapper;
import com.developer.EventClean.infrastructure.persistence.EventEntity;
import com.developer.EventClean.infrastructure.persistence.EventRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EventImplementGateway implements EventGateway {

    private final EventRepository eventRepository;

    public EventImplementGateway(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event criarEvent(Event event) throws EventIdentificandoException {
        Optional<EventEntity> eventExist = eventRepository.findByIdentificadpr(event.getIdentificador());
        if (eventExist.isPresent()){
            throw new EventIdentificandoException("Esse evento já existe");
        }
        EventEntity entity = eventRepository.save(EventEntityMapper.toEventEntity(event));
        return EventEntityMapper.toEvent(entity);
    }

    @Override
    public List<Event> listarEvent() {

        List<EventEntity> eventos = eventRepository.findAll();

        return eventos.stream().map(x -> EventEntityMapper.toEvent(x)).toList();
    }
}

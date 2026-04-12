package com.developer.EventClean.infrastructure.gateway;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.gateway.EventGateway;
import com.developer.EventClean.infrastructure.exception.DuplicateEventException;
import com.developer.EventClean.infrastructure.exception.EventNotFoundException;
import com.developer.EventClean.infrastructure.mapper.EventEntityMapper;
import com.developer.EventClean.infrastructure.persistence.EventEntity;
import com.developer.EventClean.infrastructure.persistence.EventRepository;
import org.aspectj.weaver.ast.Not;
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
    public Event criarEvent(Event event)  {
        Optional<EventEntity> eventExist = eventRepository.findByIdentificador(event.getIdentificador());
        if (eventExist.isPresent()){
            throw new DuplicateEventException("Esse evento já existe");
        }
        EventEntity entity = eventRepository.save(EventEntityMapper.toEventEntity(event));
        return EventEntityMapper.toEvent(entity);
    }

    @Override
    public List<Event> listarEvent() {

        List<EventEntity> eventos = eventRepository.findAll();

        return eventos.stream().map(x -> EventEntityMapper.toEvent(x)).toList();
    }

    @Override
    public Event buscarEvent(String identificador) {
        Optional<EventEntity> findEvent = eventRepository.findByIdentificador(identificador);
        if (findEvent.isEmpty()){
            throw new EventNotFoundException("Esse evento nao existe");
        }
        return EventEntityMapper.toEvent(findEvent.get());
    }
}

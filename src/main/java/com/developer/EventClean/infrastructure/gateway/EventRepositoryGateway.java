package com.developer.EventClean.infrastructure.gateway;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.gateway.EventGateway;
import com.developer.EventClean.infrastructure.mapper.EventEntityMapper;
import com.developer.EventClean.infrastructure.persistence.EventEntity;
import com.developer.EventClean.infrastructure.persistence.EventRepository;
import org.springframework.stereotype.Component;

@Component
public class EventRepositoryGateway implements EventGateway {

    private final EventRepository eventRepository;

    public EventRepositoryGateway(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event criarEvent(Event event) {
       EventEntity entity = eventRepository.save(EventEntityMapper.toEventEntity(event));
       return EventEntityMapper.toEvent(entity);
    }
}

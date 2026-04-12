package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.gateway.EventGateway;
import com.developer.EventClean.infrastructure.exception.DuplicateEventException;

public class criarEventoCaseImpl implements criarEventoCase {

    private final EventGateway eventGateway;

    public criarEventoCaseImpl(EventGateway eventGateway) {
        this.eventGateway = eventGateway;
    }

    @Override
    public Event execute(Event event) throws DuplicateEventException {
        return eventGateway.criarEvent(event);
    }
}

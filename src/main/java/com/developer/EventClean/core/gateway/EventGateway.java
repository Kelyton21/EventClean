package com.developer.EventClean.core.gateway;

import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.dto.EventResponse;
import com.developer.EventClean.infrastructure.exception.EventIdentificandoException;

import java.util.List;

public interface EventGateway {
    public Event criarEvent(Event event) throws EventIdentificandoException;

    public List<Event> listarEvent();
}

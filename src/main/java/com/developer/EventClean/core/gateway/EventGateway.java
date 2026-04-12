package com.developer.EventClean.core.gateway;

import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.infrastructure.exception.DuplicateEventException;

import java.util.List;

public interface EventGateway {
    public Event criarEvent(Event event) throws DuplicateEventException;

    public List<Event> listarEvent();

    public Event buscarEvent(String identificador);
}

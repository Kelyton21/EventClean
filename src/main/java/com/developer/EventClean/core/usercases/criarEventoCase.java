package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.infrastructure.exception.DuplicateEventException;

public interface criarEventoCase {
    public Event execute(Event event) throws DuplicateEventException;
}

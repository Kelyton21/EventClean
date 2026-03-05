package com.developer.EventClean.core.gateway;

import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.dto.EventResponse;

import java.util.List;

public interface EventGateway {
    public Event criarEvent(Event event);

    public List<EventResponse> listarEvent();
}

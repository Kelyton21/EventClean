package com.developer.EventClean.core.gateway;

import com.developer.EventClean.core.entities.Event.Event;

public interface EventGateway {
    public Event criarEvent(Event event);
}

package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.dto.EventResponse;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.gateway.EventGateway;

import java.util.List;

public class buscarEventoCaseImpl implements buscarEventoCase{

    private EventGateway gateway;

    public buscarEventoCaseImpl(EventGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public List<Event> execute() {
        return gateway.listarEvent();
    }
}

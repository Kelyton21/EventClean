package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.entities.Event.Event;
import com.developer.EventClean.core.gateway.EventGateway;

public class filtroIdentificadorCaseImp implements filtroIdentificadorCase {

    EventGateway eventGateway;

    public filtroIdentificadorCaseImp(EventGateway eventGateway) {
        this.eventGateway = eventGateway;
    }

    @Override
    public Event execute(String identificador) {
        return eventGateway.buscarEvent(identificador);
    }
}

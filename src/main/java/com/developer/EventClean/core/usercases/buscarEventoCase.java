package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.dto.EventResponse;
import com.developer.EventClean.core.entities.Event.Event;

import java.util.List;


public interface buscarEventoCase {
    public List<Event> execute();
}

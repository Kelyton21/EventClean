package com.developer.EventClean.core.usercases;


import com.developer.EventClean.core.entities.Event.Event;

public interface atualizarEventoCase {

    public Event execute(Event event, Integer id);
}

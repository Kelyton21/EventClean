package com.developer.EventClean.core.usercases;
import com.developer.EventClean.core.dto.EventResponse;

import java.util.List;


public interface buscarEventoCase {
    public List<EventResponse> execute();
}

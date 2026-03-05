package com.developer.EventClean.infrastructure.presentation;
import com.developer.EventClean.core.usercases.criarEventoCase;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.dto.EventNotIdDTO;
import com.developer.EventClean.infrastructure.mapper.EventMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/event")
public class EventController {

    private final criarEventoCase criarEventoCase;

    public EventController(criarEventoCase criarEvento) {
        criarEventoCase = criarEvento;
    }

    @PostMapping
    public ResponseEntity<Integer> criarEvento(@RequestBody EventNotIdDTO event){
        var entity = criarEventoCase.execute(EventMapper.toEvent(event));
        var dto = EventMapper.toDto(entity);
        return ResponseEntity.ok(dto.id());
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> listarEvento(){
        List<EventDTO> events = new ArrayList<>();
        return ResponseEntity.ok(events);
    }
}

package com.developer.EventClean.infrastructure.presentation;
import com.developer.EventClean.core.usercases.buscarEventoCase;
import com.developer.EventClean.core.usercases.criarEventoCase;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.dto.EventNotIdDTO;
import com.developer.EventClean.infrastructure.mapper.EventMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/event")
public class EventController {

    private final criarEventoCase criarEventoCase;

    private final buscarEventoCase buscarEvento;

    public EventController(criarEventoCase criarEvento, buscarEventoCase buscarEventoCase) {
        criarEventoCase = criarEvento;
        this.buscarEvento = buscarEventoCase;
    }

    @PostMapping
    public ResponseEntity<Integer> criarEvento(@RequestBody EventNotIdDTO event){
        var entity = criarEventoCase.execute(EventMapper.toEvent(event));
        var dto = EventMapper.toDto(entity);
        return ResponseEntity.ok(dto.id());
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> listarEvento(){

       var events = buscarEvento.execute().stream().map(x -> EventMapper.toDto(x)).toList();

        return ResponseEntity.ok(events);
    }
}

package com.developer.EventClean.infrastructure.presentation;
import com.developer.EventClean.core.usercases.buscarEventoCase;
import com.developer.EventClean.core.usercases.criarEventoCase;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.dto.EventNotIdDTO;
import com.developer.EventClean.infrastructure.mapper.EventMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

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
    public ResponseEntity<Map<String, Object>> criarEvento(@RequestBody EventNotIdDTO event){
        var entity = criarEventoCase.execute(EventMapper.toEvent(event));
        var dto = EventMapper.toDto(entity);

        Map<String,Object> response = new HashMap<>();

        response.put("Messagem: ","Evento cadastrado com sucesso");
        response.put("ID: ",dto.id());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> listarEvento(){

       var events = buscarEvento.execute().stream().map(x -> EventMapper.toDto(x)).toList();

        return ResponseEntity.ok(events);
    }
}

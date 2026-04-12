package com.developer.EventClean.infrastructure.presentation;
import com.developer.EventClean.core.usercases.buscarEventoCase;
import com.developer.EventClean.core.usercases.criarEventoCase;
import com.developer.EventClean.core.usercases.filtroIdentificadorCase;
import com.developer.EventClean.infrastructure.dto.EventDTO;
import com.developer.EventClean.infrastructure.dto.EventNotIdDTO;
import com.developer.EventClean.infrastructure.exception.DuplicateEventException;
import com.developer.EventClean.infrastructure.mapper.EventEntityMapper;
import com.developer.EventClean.infrastructure.mapper.EventMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/event")
public class EventController {

    private final criarEventoCase criarEventoCase;

    private final buscarEventoCase buscarEvento;

    private final filtroIdentificadorCase filtroIdentificador;

    public EventController(com.developer.EventClean.core.usercases.criarEventoCase criarEventoCase, buscarEventoCase buscarEvento, filtroIdentificadorCase filtroIdentificador) {
        this.criarEventoCase = criarEventoCase;
        this.buscarEvento = buscarEvento;
        this.filtroIdentificador = filtroIdentificador;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarEvent(@RequestBody EventNotIdDTO event) throws DuplicateEventException {
        var entity = criarEventoCase.execute(EventMapper.toEvent(event));
        var dto = EventMapper.toDto(entity);

        Map<String,Object> response = new HashMap<>();

        response.put("Messagem: ","Evento cadastrado com sucesso");
        response.put("ID: ",dto.id());

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EventDTO>> listarEvent(){

       var events = buscarEvento.execute().stream().map(x -> EventMapper.toDto(x)).toList();

        return ResponseEntity.ok(events);
    }

    @GetMapping("/{identificador}")
    public ResponseEntity<EventDTO> buscarEvent(@PathVariable String identificador){
        var entity = filtroIdentificador.execute(identificador);
        return ResponseEntity.ok(EventMapper.toDto(entity));
    }
}

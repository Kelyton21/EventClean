package com.developer.EventClean.core.entities.Event;

public class EventMapper {
    public static Event toEvent(EventCreateDTO dto){
        Event event = new Event();
        event.setTitulo(dto.titulo());
        event.setCapacidade(dto.capacidade());
        event.setDataInicio(dto.dataInicio());
        event.setDateFim(dto.dateFim());
        event.setDescricao(dto.descricao());
        event.setLocal(dto.local());

        return event;
    }
    public static EventDTO toDto(Event event){
        return new EventDTO(
                event.getId(),
                event.getTitulo(),
                event.getDescricao(),
                event.getDataInicio(),
                event.getDateFim(),
                event.getCapacidade(),
                event.getLocal()
        );
    }
}

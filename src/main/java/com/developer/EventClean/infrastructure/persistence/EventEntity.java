package com.developer.EventClean.infrastructure.persistence;
import com.developer.EventClean.core.enums.TypeEvent;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "event") 
public class EventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String titulo;

    private String descricao;
    private LocalDate dataInicio;
    private LocalDate dateFim;

    private Integer capacidade;
    @Column(name = "local_evento")
    private String local;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TypeEvent tipo;
    private String identificador;


    public EventEntity(Integer id, String titulo, String descricao, String identificador ,LocalDate dataInicio, LocalDate dateFim, Integer capacidade, String local, TypeEvent tipo) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dateFim = dateFim;
        this.capacidade = capacidade;
        this.local = local;
        this.tipo = tipo;
        this.identificador = identificador;
    }

    public EventEntity() {
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDateFim() {
        return dateFim;
    }

    public void setDateFim(LocalDate dateFim) {
        this.dateFim = dateFim;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public TypeEvent getTipo() {
        return tipo;
    }

    public void setTipo(TypeEvent tipo) {
        this.tipo = tipo;
    }
}


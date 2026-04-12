package com.developer.EventClean.infrastructure.beans;
import com.developer.EventClean.core.gateway.EventGateway;
import com.developer.EventClean.core.usercases.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeanConfiguration {

    @Bean
    public criarEventoCase CriarEvent(EventGateway gateway){
        return new criarEventoCaseImpl(gateway);
    }

    @Bean
    public buscarEventoCase listarEventCase(EventGateway gateway){
        return new buscarEventoCaseImpl(gateway);
    }

    @Bean
    public filtroIdentificadorCase buscarEvent(EventGateway gateway){return new filtroIdentificadorCaseImp(gateway);}
}

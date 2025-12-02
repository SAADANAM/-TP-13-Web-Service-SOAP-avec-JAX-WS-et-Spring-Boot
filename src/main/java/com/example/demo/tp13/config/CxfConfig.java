package com.example.demo.tp13.config;

import com.example.demo.tp13.ws.CompteSoapService;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class CxfConfig {

    // SOAP endpoint configuration for account-related services
    private CompteSoapService compteSoapService;
    private Bus bus;

    @Bean
    public EndpointImpl endpoint() {
        EndpointImpl compteEndpoint = new EndpointImpl(bus, compteSoapService);
        compteEndpoint.publish("/ws");
        return compteEndpoint;
    }
}
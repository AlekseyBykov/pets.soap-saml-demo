package dev.abykov.finance.soap;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.xml.ws.Endpoint;

@Configuration
public class CxfConfig {
    @Bean
    public Endpoint paymentEndpoint(Bus bus, PaymentService implementor) {
        EndpointImpl ep = new EndpointImpl(bus, implementor);
        ep.publish("/payment"); // итоговый URL: /services/payment
        return ep;
    }
}

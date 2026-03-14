package com.eazybytes.gatewayserver.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

@Configuration
public class ResponseTraceFilter {
    @Autowired
    UtillFilter utillFilter;

    public  static Logger logger= LoggerFactory.getLogger(ResponseTraceFilter.class);

    @Bean

    public GlobalFilter postGlobalFilter(){

        return ((exchange, chain) -> chain.filter(exchange).then(Mono.fromRunnable(

                ()->{

                    HttpHeaders httpHeaders =exchange.getRequest().getHeaders();
                    String correlationId=utillFilter.getCorrelation_Id(httpHeaders);
                    logger.debug("Updated the correlation id to the outbound headers: {}", correlationId);
                    exchange.getResponse().getHeaders().add(UtillFilter.CORRELATION_ID,correlationId);

                }
        )));
    }
}

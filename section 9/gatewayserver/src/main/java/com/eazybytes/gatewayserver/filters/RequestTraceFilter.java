package com.eazybytes.gatewayserver.filters;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Order(1)
@Component
public class RequestTraceFilter implements GlobalFilter {
    public static final Logger logger= LoggerFactory.getLogger(RequestTraceFilter.class);
    @Autowired
    UtillFilter utillFilter;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders httpHeaders =exchange.getRequest().getHeaders();
        if(isCorrelation(httpHeaders)){
            logger.debug("eazyBank-correlation-id found in RequestTraceFilter : {}",utillFilter.getCorrelation_Id(httpHeaders));

        }else {
            String correlation_id=generateCorrelationId();
            exchange= utillFilter.setCorrelationId(exchange,correlation_id);
            logger.debug("eazyBank-correlation-id generated in RequestTraceFilter : {}",correlation_id);

        }
        return chain.filter(exchange);
    }



    public boolean isCorrelation(HttpHeaders httpHeaders){

        if(utillFilter.getCorrelation_Id(httpHeaders) !=null){
            return true;
        }else {
            return false;
        }

    }


    public String generateCorrelationId(){

        return UUID.randomUUID().toString();
    }


}

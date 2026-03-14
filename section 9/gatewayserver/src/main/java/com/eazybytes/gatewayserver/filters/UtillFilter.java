package com.eazybytes.gatewayserver.filters;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import java.util.List;


@Component
public class UtillFilter {

    public static final String CORRELATION_ID = "eazyBank-correlation-id";


    public String getCorrelation_Id(HttpHeaders httpHeaders) {

        if (httpHeaders.get(CORRELATION_ID) != null) {
            List<String> httpHeadersList = httpHeaders.get(CORRELATION_ID);
            return  httpHeadersList.stream().findFirst().get();
        }else{
            return null;
        }

    }


    public ServerWebExchange setRequestHeader(ServerWebExchange exchange,String name,String value){

        return exchange.mutate().request(exchange.getRequest().mutate().header(name,value).build()).build();
    }


    public ServerWebExchange setCorrelationId( ServerWebExchange exchange ,String Correlation){

        return setRequestHeader(exchange,CORRELATION_ID,Correlation);
    }



}




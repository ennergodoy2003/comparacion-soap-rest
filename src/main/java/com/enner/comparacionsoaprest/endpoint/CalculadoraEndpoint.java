package com.enner.comparacionsoaprest.endpoint;

import com.enner.comparacionsoaprest.model.SumarRequest;
import com.enner.comparacionsoaprest.model.SumarResponse;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CalculadoraEndpoint {

    private static final String NAMESPACE_URI = "http://www.enner.com/calculadora";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "sumarRequest")
    @ResponsePayload
    public SumarResponse sumar(@RequestPayload SumarRequest request) {


        SumarResponse response = new SumarResponse();

        response.setResultado(
                request.getNumero1() + request.getNumero2()
        );

        return response;
    }

}
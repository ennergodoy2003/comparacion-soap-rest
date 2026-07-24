
package com.enner.comparacionsoaprest.rest;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalculadoraController {


    @PostMapping("/suma")
    public SumaResponse sumar(@RequestBody SumaRequest request){

        int resultado = request.getNumero1() + request.getNumero2() ;

        return new SumaResponse(resultado);


    }

}
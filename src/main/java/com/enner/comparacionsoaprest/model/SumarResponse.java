package com.enner.comparacionsoaprest.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "sumarResponse", namespace = "http://www.enner.com/calculadora")
@XmlAccessorType(XmlAccessType.FIELD)
public class SumarResponse {

    private int resultado;

    public int getResultado() {
        return resultado;
    }

    public void setResultado(int resultado)
    {
        this.resultado = resultado;
    }



}
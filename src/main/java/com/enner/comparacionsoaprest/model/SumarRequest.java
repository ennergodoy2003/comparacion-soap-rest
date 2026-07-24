package com.enner.comparacionsoaprest.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(
        name = "sumarRequest",
        namespace = "http://www.enner.com/calculadora"
)
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {"numero1", "numero2"})
public class SumarRequest {

    @XmlElement(
            name = "numero1",
            namespace = "http://www.enner.com/calculadora"
    )
    private int numero1;

    @XmlElement(
            name = "numero2",
            namespace = "http://www.enner.com/calculadora"
    )
    private int numero2;

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;

    }




}
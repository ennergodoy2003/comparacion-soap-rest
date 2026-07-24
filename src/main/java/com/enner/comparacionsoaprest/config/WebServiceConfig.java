package com.enner.comparacionsoaprest.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.core.io.ClassPathResource;

import org.springframework.ws.config.annotation.EnableWs;



import org.springframework.ws.transport.http.MessageDispatcherServlet;

import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;

@EnableWs
@Configuration
public class WebServiceConfig {

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();

        servlet.setApplicationContext(applicationContext);

        servlet.setTransformWsdlLocations(true);

        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "calculadora")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema calculadoraSchema) {

        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();

        definition.setPortTypeName("CalculadoraPort");

        definition.setLocationUri("/ws");

        definition.setTargetNamespace("http://www.enner.com/calculadora");

        definition.setSchema(calculadoraSchema);

        return definition;
    }

    @Bean
    public XsdSchema calculadoraSchema() {

        return new SimpleXsdSchema(
                new ClassPathResource("xsd/calculadora.xsd"));
    }

}
# ComparacionSoapRest

Proyecto que implementa una misma operación (suma de tres números) utilizando dos estilos de servicios web distintos: **SOAP** y **REST**, con el objetivo de comparar ambos enfoques.

##  Requisitos del proyecto

- **Java:** 20
- **Gestor de dependencias:** Maven
- **IDE utilizado:** IntelliJ IDEA
- **Framework:** Spring Boot + Spring-WS (para el servicio SOAP)
- **Herramienta de pruebas:** Postman

##  Instrucciones para ejecutar el proyecto

1. Clonar o abrir el proyecto en IntelliJ IDEA.
2. Verificar que el JDK configurado sea la versión 20.
3. Dejar que Maven descargue las dependencias (`pom.xml`).
4. Ejecutar la clase principal `ComparacionSoapRestApplication`.
5. La aplicación levantará un servidor embebido en el puerto `8080`.

##  Cómo consumir el servicio SOAP

**WSDL disponible en:**
```
http://localhost:8080/ws/calculadora.wsdl
```

**Endpoint del servicio:**
```
http://localhost:8080/ws
```

**Petición de ejemplo (enviar por Postman, como Body → raw → XML, con método POST):**

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:cal="http://www.enner.com/calculadora">

    <soapenv:Header/>

    <soapenv:Body>
        <cal:sumarRequest>
            <cal:numero1>10</cal:numero1>
            <cal:numero2>20</cal:numero2>
        </cal:sumarRequest>
    </soapenv:Body>

</soapenv:Envelope>
```

**Respuesta obtenida:**

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
    <SOAP-ENV:Header/>
    <SOAP-ENV:Body>
        <ns3:sumarResponse xmlns:ns3="http://www.enner.com/calculadora">
            <resultado>30</resultado>
        </ns3:sumarResponse>
    </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

##  Cómo consumir el servicio REST

**Endpoint:**
```
POST http://localhost:8080/api/suma
```

**Body (JSON):**
```json
{
    "numero1": 10,
    "numero2": 20,
}
```

**Respuesta (JSON):**
```json
{
    "resultado": 30,
}
```

##  Comparación entre SOAP y REST

Al desarrollar ambos servicios note varias diferencias importantes. SOAP requiere trabajar con XML y depende de un contrato más rígido definido a través del WSDL, lo que implicó crear más clases (endpoint, request, response, configuración del WebService) y manejar namespaces para que la comunicación funcionara correctamente. REST, en cambio, resultó más sencillo y rápido de implementar, ya que solo fue necesario definir un controlador con su modelo de entrada y salida en JSON, sin necesidad de generar un contrato adicional. En cuanto a los casos de uso, considero que SOAP es más adecuado en entornos donde se requiere mayor seguridad, transacciones formales y contratos estrictos entre sistemas, como en aplicaciones bancarias o integraciones empresariales críticas. Por otro lado, REST es más apropiado para aplicaciones modernas, ágiles y orientadas a la web o dispositivos móviles, donde se prioriza la simplicidad, el bajo acoplamiento y la velocidad de desarrollo.

##  Capturas de las pruebas

### Servicio SOAP

![PRUEBA SOAP](imagenes/SOAP.png)

### Servicio REST

![PRUEBA REST](imagenes/REST.png)

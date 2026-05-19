package com.ebelge.service.gib;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GibSoapClient {

    @Value("${gib.endpoint}")
    private String gibEndpoint;

    public String sendSoapRequest(String xml, String documentType) {
        // Production'da gerçek GIB WSDL çağrısı burada yapılır
        // javax.xml.soap.SOAPConnection veya Spring WebServiceTemplate kullanılabilir
        // Token alma, imza atma ve hata yönetimi burada olmalıdır
        return "GIB_SOAP_SUCCESS_" + documentType;
    }
}

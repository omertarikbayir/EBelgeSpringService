package com.ebelge.service.gib;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@Component
public class GibClient {

    @Value("${gib.endpoint}")
    private String gibEndpoint;

    private final RestTemplate restTemplate = new RestTemplate();

    public String sendToGib(String xml, String documentType) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_XML);
            HttpEntity<String> entity = new HttpEntity<>(xml, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(gibEndpoint + "/submit", entity, String.class);
            return response.getBody();
        } catch (Exception e) {
            throw new GibSubmissionException("GIB gönderim hatası: " + e.getMessage(), e);
        }
    }
}

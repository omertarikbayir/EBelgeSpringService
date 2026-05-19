package com.ebelge.service;

import com.ebelge.service.gib.GibSoapClient;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GibSoapClientTest {

    @Test
    void testSoapClientResponse() {
        GibSoapClient client = new GibSoapClient();
        String result = client.sendSoapRequest("<xml/>", "EFATURA");
        assertTrue(result.contains("SOAP_SUCCESS"));
    }
}

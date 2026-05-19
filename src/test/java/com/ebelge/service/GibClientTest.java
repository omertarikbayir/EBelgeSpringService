package com.ebelge.service;

import com.ebelge.service.gib.GibClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class GibClientTest {

    @Autowired
    private GibClient gibClient;

    @Test
    void testGibClientNotNull() {
        assertNotNull(gibClient);
    }
}

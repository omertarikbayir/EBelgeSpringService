package com.ebelge.service;

import com.ebelge.service.signature.DigitalSignatureValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DigitalSignatureValidatorTest {

    @Test
    void testInvalidSignature() {
        DigitalSignatureValidator validator = new DigitalSignatureValidator();
        boolean result = validator.validateSignature("<xml>no signature</xml>");
        assertFalse(result);
    }
}

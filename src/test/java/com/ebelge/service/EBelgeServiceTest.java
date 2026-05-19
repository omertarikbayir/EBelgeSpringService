package com.ebelge.service;

import com.ebelge.service.entity.EBelgeDocument;
import com.ebelge.service.service.EBelgeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EBelgeServiceTest {

    @Autowired
    private EBelgeService service;

    @Test
    void testSaveDocument() {
        EBelgeDocument doc = new EBelgeDocument();
        doc.setUuid("test-uuid-123");
        doc.setDocumentType("EFATURA");
        doc.setXmlContent("<xml/>");

        EBelgeDocument saved = service.saveDocument(doc);
        assertNotNull(saved.getId());
    }
}

package com.ebelge.service.controller;

import com.ebelge.service.entity.EBelgeDocument;
import com.ebelge.service.service.EBelgeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/eirsaliye")
public class EIrsaliyeController {

    private final EBelgeService service;

    public EIrsaliyeController(EBelgeService service) {
        this.service = service;
    }

    @PostMapping
    public EBelgeDocument createEIrsaliye(@RequestBody EBelgeDocument document) {
        document.setDocumentType("EIRSALIYE");
        return service.saveDocument(document);
    }
}

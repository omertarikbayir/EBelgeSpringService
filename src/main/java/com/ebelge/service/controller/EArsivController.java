package com.ebelge.service.controller;

import com.ebelge.service.entity.EBelgeDocument;
import com.ebelge.service.service.EBelgeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/earsiv")
public class EArsivController {

    private final EBelgeService service;

    public EArsivController(EBelgeService service) {
        this.service = service;
    }

    @PostMapping
    public EBelgeDocument createEArsiv(@RequestBody EBelgeDocument document) {
        document.setDocumentType("EARSIV");
        return service.saveDocument(document);
    }
}

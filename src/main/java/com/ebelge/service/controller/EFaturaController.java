package com.ebelge.service.controller;

import com.ebelge.service.entity.EBelgeDocument;
import com.ebelge.service.service.EBelgeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/efatura")
public class EFaturaController {

    private final EBelgeService service;

    public EFaturaController(EBelgeService service) {
        this.service = service;
    }

    @PostMapping
    public EBelgeDocument createEFatura(@RequestBody EBelgeDocument document) {
        document.setDocumentType("EFATURA");
        return service.saveDocument(document);
    }
}

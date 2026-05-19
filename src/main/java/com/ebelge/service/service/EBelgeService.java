package com.ebelge.service.service;

import com.ebelge.service.entity.EBelgeDocument;
import com.ebelge.service.gib.GibClient;
import com.ebelge.service.repository.EBelgeDocumentRepository;
import org.springframework.stereotype.Service;

@Service
public class EBelgeService {

    private final EBelgeDocumentRepository repository;
    private final GibClient gibClient;

    public EBelgeService(EBelgeDocumentRepository repository, GibClient gibClient) {
        this.repository = repository;
        this.gibClient = gibClient;
    }

    public EBelgeDocument saveDocument(EBelgeDocument document) {
        return repository.save(document);
    }

    public EBelgeDocument findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }

    public String submitToGib(EBelgeDocument document) {
        return gibClient.sendToGib(document.getXmlContent(), document.getDocumentType());
    }
}

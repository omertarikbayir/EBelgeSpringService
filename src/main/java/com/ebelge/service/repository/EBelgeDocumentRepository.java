package com.ebelge.service.repository;

import com.ebelge.service.entity.EBelgeDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EBelgeDocumentRepository extends JpaRepository<EBelgeDocument, Long> {
    EBelgeDocument findByUuid(String uuid);
}

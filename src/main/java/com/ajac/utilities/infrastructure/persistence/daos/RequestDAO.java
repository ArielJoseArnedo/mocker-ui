package com.ajac.utilities.infrastructure.persistence.daos;

import com.ajac.utilities.infrastructure.persistence.entities.RequestDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface RequestDAO extends ReactiveMongoRepository<RequestDocument, String> {

  Mono<RequestDocument> findRequestDocumentByMethodAndPath(String method, String path);

}

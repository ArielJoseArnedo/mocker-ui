package com.ajac.utilities.infrastructure.persistence.daos;

import com.ajac.utilities.infrastructure.persistence.entities.ResponseDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ResponseDAO extends ReactiveMongoRepository<ResponseDocument, String> {

  Flux<ResponseDocument> findResponseDocumentByRequestId(String requestId);
}

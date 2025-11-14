package com.ajac.utilities.infrastructure.repositories;

import com.ajac.utilities.application.ports.PathInformationRepository;
import com.ajac.utilities.domain.apis.PathInformation;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import com.ajac.utilities.infrastructure.persistence.daos.RequestDAO;
import com.ajac.utilities.infrastructure.persistence.daos.ResponseDAO;
import com.ajac.utilities.infrastructure.persistence.entities.RequestDocument;
import com.ajac.utilities.infrastructure.persistence.entities.ResponseDocument;
import com.ajac.utilities.infrastructure.persistence.mappers.DocumentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class PathInformationMongoRepository implements PathInformationRepository {

  private final RequestDAO requestDAO;
  private final ResponseDAO responseDAO;
  private final DocumentMapper documentMapper;

  @Override
  public Mono<Void> save(Request request, Response response) {
    return Mono.fromCallable(() -> documentMapper.toDocument(request))
      .flatMap(requestDAO::save)
      .flatMap(requestDocument -> save(requestDocument, response))
      .then();
  }

  public Mono<PathInformation> findByMethodAndPath(String method, String path) {
    return requestDAO.findAll()
      .filter(req -> req.getMethod().equals(method) && req.getPath().equals(path))
      .next()
      .flatMap(requestDocument ->
        responseDAO.findResponseDocumentByRequestId(requestDocument.getId())
          .collectList()
          .map(responses -> documentMapper.toPathInformation(requestDocument, responses))
      );
  }

/*  @Override
  public Mono<PathInformation> findByMethodAndPath(String method, String path) {
    return requestDAO.findRequestDocumentByMethodAndPath(method, path)
      .flatMap(requestDocument ->
        responseDAO.findByRequestId(requestDocument.getId())
          .collectList()
          .map(responses -> documentMapper.toPathInformation(requestDocument, responses))
      );
  }*/

  public Mono<ResponseDocument> save(RequestDocument request, Response response) {
    return Mono.fromCallable(() -> {
      final ResponseDocument document = documentMapper.toDocument(response);
      document.setRequestId(request.getId());
      return document;
    }).flatMap(responseDAO::save);
  }
}

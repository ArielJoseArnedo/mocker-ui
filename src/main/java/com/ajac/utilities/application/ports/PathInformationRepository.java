package com.ajac.utilities.application.ports;

import com.ajac.utilities.domain.apis.PathInformation;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import reactor.core.publisher.Mono;

public interface PathInformationRepository {

  Mono<Void> save(Request request, Response response);

  Mono<PathInformation> findByMethodAndPath(String method, String path);
}

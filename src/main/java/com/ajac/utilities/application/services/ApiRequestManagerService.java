package com.ajac.utilities.application.services;

import com.ajac.utilities.application.ports.PathInformationRepository;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ApiRequestManagerService {

  private final PathInformationRepository pathInformationRepository;

  public Mono<Void> save(Request request, Response response) {
    return pathInformationRepository.save(request, response);
  }
}

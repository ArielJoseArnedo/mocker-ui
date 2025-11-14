package com.ajac.utilities.infrastructure.persistence.mappers;

import com.ajac.utilities.domain.apis.PathInformation;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import com.ajac.utilities.infrastructure.persistence.entities.RequestDocument;
import com.ajac.utilities.infrastructure.persistence.entities.ResponseDocument;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DocumentMapper {

  @Mapping(target = "id", ignore = true)
  RequestDocument toDocument(Request request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "requestId", ignore = true)
  ResponseDocument toDocument(Response response);

  @Mapping(target = "request", source = "requestDocument", qualifiedByName = "toDomainRequest")
  @Mapping(target = "responses", source = "responseDocuments", qualifiedByName = "toDomainResponseList")
  PathInformation toPathInformation(RequestDocument requestDocument, List<ResponseDocument> responseDocuments);

  @Named("toDomainRequest")
  Request toDomain(RequestDocument requestDocument);

  @Named("toDomainResponseList")
  List<Response> toDomain(List<ResponseDocument> responseDocuments);

  Response toDomain(ResponseDocument responseDocument);

}

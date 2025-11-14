package com.ajac.utilities.domain.apis;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PathInformation {
  private Request request;
  private List<Response> responses;
}

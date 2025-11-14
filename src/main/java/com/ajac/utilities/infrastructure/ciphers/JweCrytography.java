package com.ajac.utilities.infrastructure.ciphers;

import com.ajac.utilities.application.ports.Cryptography;
import reactor.core.publisher.Mono;

public class JweCrytography implements Cryptography {



  @Override
  public boolean isSupported(String cipherName) {
    return "JWE".equalsIgnoreCase(cipherName);
  }

  @Override
  public Mono<String> encrypt(String plainText) {
    return null;
  }

  @Override
  public Mono<String> decrypt(String cipherText) {
    return null;
  }
}

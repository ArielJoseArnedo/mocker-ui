package com.ajac.utilities.application.ports;

import reactor.core.publisher.Mono;

public interface Cryptography {

  boolean isSupported(String cipherName);

  Mono<String> encrypt(String plainText);

  Mono<String> decrypt(String cipherText);
}

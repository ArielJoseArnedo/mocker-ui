package com.ajac.utilities.application.services;

import com.ajac.utilities.application.ports.Cryptography;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CryptographyService {

  private final List<Cryptography> cryptographies;

    public Mono<String> encrypt(String data, String cipherName) {
        return cryptographies.stream()
            .filter(crypto -> crypto.isSupported(cipherName))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No cryptography method found for: " + cipherName))
            .encrypt(data);
    }

    public Mono<String> decrypt(String data, String cipherName) {
        return cryptographies.stream()
            .filter(crypto -> crypto.isSupported(cipherName))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No cryptography method found for: " + cipherName))
            .decrypt(data);
    }
}

package ru.team.core.service;

import org.springframework.http.ResponseEntity;
import ru.team.core.dto.ActivationResponse;
import ru.team.core.dto.RegistrationRequestCore;
import ru.team.core.dto.RegistrationResponse;

public interface RegistrationCoreService {
    ResponseEntity<RegistrationResponse> register(RegistrationRequestCore request);

    ResponseEntity<ActivationResponse> activate(String activationKey);
}
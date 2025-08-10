package ru.team.core.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.team.core.dto.ActivationResponse;
import ru.team.core.dto.RegistrationRequestCore;
import ru.team.core.dto.RegistrationResponse;
import ru.team.core.service.impl.RegistrationCoreServiceImpl;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RegistrationCoreController {
    private final RegistrationCoreServiceImpl registrationCoreService;

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> register(@RequestBody RegistrationRequestCore request) {
        return registrationCoreService.register(request);
    }

    @GetMapping("/activate")
    public ResponseEntity<ActivationResponse> activate(@RequestParam("uuid") String uuid) {
        return registrationCoreService.activate(uuid);
    }
}
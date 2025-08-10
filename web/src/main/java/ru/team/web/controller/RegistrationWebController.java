package ru.team.web.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.team.core.dto.ActivationResponse;
import ru.team.core.dto.RegistrationRequestCore;
import ru.team.core.dto.RegistrationResponse;
import ru.team.web.dto.RegistrationRequest;
import ru.team.web.feign.UserCoreServiceClient;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@SecurityRequirement(name = "library-users")
public class RegistrationWebController {
    private final UserCoreServiceClient userCoreServiceClientClient;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegistrationRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest()
                    .body(new RegistrationResponse("error", "passwords do not match, try again"));
        }
        RegistrationRequestCore coreRequest = convertToCore(request);
        RegistrationResponse response = userCoreServiceClientClient.registerUser(coreRequest);
        if ("error".equals(response.getStatus())) {
            return ResponseEntity.badRequest()
                    .body(new RegistrationResponse(response.getStatus(), response.getMessage()));
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
    }

    private RegistrationRequestCore convertToCore(RegistrationRequest request) {
        String phone = (request.getPhone() != null && !request.getPhone().isEmpty()) ? request.getPhone() : null;
        return new RegistrationRequestCore(request.getEmail(), request.getPassword(), phone);
    }

    @GetMapping("/activate")
    public ResponseEntity<ActivationResponse> activate(@RequestParam("uuid") String uuid) {
        ActivationResponse response = userCoreServiceClientClient.activate(uuid);
        return ResponseEntity.ok(response);
    }
}
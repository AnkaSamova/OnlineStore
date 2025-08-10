package ru.team.core.service;

import ru.team.core.entity.User;

public interface AuthenticationCoreService {
    User authenticate(String email, String rawPassword);
}
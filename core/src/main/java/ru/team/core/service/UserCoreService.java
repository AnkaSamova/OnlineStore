package ru.team.core.service;

import ru.team.core.dto.UserDto;

import java.util.List;

public interface UserCoreService {
    UserDto getUserById(Long id);

    List<UserDto> getAllUsers();

    UserDto changeUserRole(Long id);

    void deleteUser(Long id);
}
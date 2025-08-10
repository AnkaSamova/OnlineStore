package ru.team.core.service;

public interface EmailCoreService {
    void sendActivationEmail(String toEmail, String activationLink);
}
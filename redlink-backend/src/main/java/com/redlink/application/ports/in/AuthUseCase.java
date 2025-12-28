package com.redlink.application.ports.in;

import java.util.UUID;

public interface AuthUseCase {
    UUID register(String email, String username, String rawPassword);
}

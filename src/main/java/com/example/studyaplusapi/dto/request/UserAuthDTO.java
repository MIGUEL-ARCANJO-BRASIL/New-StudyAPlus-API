package com.example.studyaplusapi.dto.request;

import java.time.LocalDateTime;

public record UserAuthDTO(
        String email,
        String password
) {
}

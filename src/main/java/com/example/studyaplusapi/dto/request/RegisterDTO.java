package com.example.studyaplusapi.dto.request;

import java.time.LocalDateTime;

public record RegisterDTO(
        String name,
        String email,
        String password,
        LocalDateTime birthDate
) {

}

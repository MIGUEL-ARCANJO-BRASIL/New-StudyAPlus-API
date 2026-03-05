package com.example.studyaplusapi.dto.response;

public record LoginResponseDTO(
        String token,
        String email,
        String password
) {
}

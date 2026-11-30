package es.fp.filmoteca.seguridad.dto;

public record LoginResponseDTO(
        String accessToken, String tokenType, long expiresInSeconds
) {}

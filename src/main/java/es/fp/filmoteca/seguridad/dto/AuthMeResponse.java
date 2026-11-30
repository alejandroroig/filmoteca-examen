package es.fp.filmoteca.seguridad.dto;

import java.util.List;

public record AuthMeResponse(String username, List<String> roles) {}

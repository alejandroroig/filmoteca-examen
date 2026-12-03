package es.fp.filmoteca.catalogo.dto;

import es.fp.filmoteca.catalogo.Pelicula;

public record PeliculaResponseDTO(Long id, String titulo, int duracion) {}
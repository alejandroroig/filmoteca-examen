package es.fp.filmoteca.catalogo.dto;

import es.fp.filmoteca.catalogo.Pelicula;

public record PeliculaResponseDTO(Long id, String titulo, int duracion) {
    public static PeliculaResponseDTO de(Pelicula p) {
        return new PeliculaResponseDTO(p.getId(), p.getTitulo(), p.getDuracion());
    }
}

package es.fp.filmoteca.catalogo;

import es.fp.filmoteca.catalogo.dto.*;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PeliculaService {
    private final PeliculaRepository peliculas;

    @Transactional(readOnly = true)
    public Page<PeliculaResponseDTO> buscar(PeliculaFiltroDTO filtro, Pageable pageable) {
        Specification<Pelicula> spec = Specification
                .where(PeliculaSpecifications.tituloContiene(filtro.titulo()));

        return peliculas.findAll(spec, pageable)
                .map(this::mapToDTO);
    }

    private PeliculaResponseDTO mapToDTO(Pelicula pelicula) {
        return new PeliculaResponseDTO(
                pelicula.getId(),
                pelicula.getTitulo(),
                pelicula.getDuracion()
        );
    }
}

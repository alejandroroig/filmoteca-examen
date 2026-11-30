package es.fp.filmoteca.catalogo;

import es.fp.filmoteca.catalogo.dto.*;
import java.util.List;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PeliculaService {
    private final PeliculaRepository peliculas;

    public PeliculaService(PeliculaRepository peliculas) {
        this.peliculas = peliculas;
    }

    public Page<PeliculaResponseDTO> buscar(PeliculaFiltroDTO filtros, Pageable pageable) {
        Specification<Pelicula> filtro = PeliculaSpecifications.tituloContiene(filtros.titulo());
        return peliculas.findAll(filtro, pageable).map(PeliculaResponseDTO::de);
    }
}

package es.fp.filmoteca.catalogo;

import es.fp.filmoteca.catalogo.dto.*;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springdoc.core.annotations.ParameterObject;


@RestController
@RequestMapping("/api/v1/peliculas")
@RequiredArgsConstructor
public class PeliculaController {
    private final PeliculaService catalogo;

    @GetMapping
    public ResponseEntity<Page<PeliculaResponseDTO>> listar(
            @ParameterObject @ModelAttribute PeliculaFiltroDTO filtro,
            @ParameterObject @PageableDefault(sort = "id") Pageable pageable) {
        return ResponseEntity.ok(catalogo.buscar(filtro, pageable));
    }
}

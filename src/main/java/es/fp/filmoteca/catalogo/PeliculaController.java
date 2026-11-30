package es.fp.filmoteca.catalogo;

import es.fp.filmoteca.catalogo.dto.*;
import java.util.List;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/peliculas")
public class PeliculaController {
    private final PeliculaService catalogo;

    public PeliculaController(PeliculaService catalogo) {
        this.catalogo = catalogo;
    }

    @GetMapping
    public Page<PeliculaResponseDTO> listar(@ModelAttribute PeliculaFiltroDTO filtro,
                                        @PageableDefault(sort = "id") Pageable pageable) {
        return catalogo.buscar(filtro, pageable);
    }
}

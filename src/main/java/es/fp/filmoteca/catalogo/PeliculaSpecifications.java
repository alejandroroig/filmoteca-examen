package es.fp.filmoteca.catalogo;

import java.util.Locale;
import org.springframework.data.jpa.domain.Specification;

public final class PeliculaSpecifications {
    private PeliculaSpecifications() {}

    public static Specification<Pelicula> tituloContiene(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return Specification.unrestricted();
        }
        String patron = "%" + titulo.trim().toLowerCase(Locale.ROOT) + "%";
        return (root, query, cb) -> cb.like(cb.lower(root.get("titulo")), patron);
    }
}

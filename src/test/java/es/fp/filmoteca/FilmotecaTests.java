package es.fp.filmoteca;

import java.util.Map;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import org.springframework.test.context.ActiveProfiles;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Testcontainers
@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class FilmotecaTests {
    @Container
    @ServiceConnection
    static final PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:18-alpine");

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    String tokenDe(String usuario) throws Exception {
        String respuesta = mvc.perform(post("/api/v1/auth/login").contentType("application/json")
                .content(json.writeValueAsString(Map.of("username", usuario, "password", "cine123"))))
            .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        return json.readTree(respuesta).get("accessToken").asString();
    }

    @Test
    void catalogoPublicoBuscaPorTitulo() throws Exception {
        mvc.perform(get("/api/v1/peliculas").param("titulo", "LUNA"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.totalElements").value(3));
    }


    @Test
    void lectorConsultaSuPerfilConTokenReal() throws Exception {
        mvc.perform(get("/api/v1/auth/me").header("Authorization", "Bearer " + tokenDe("ana")))
            .andExpect(status().isOk()).andExpect(jsonPath("$.username").value("ana"));
    }
}

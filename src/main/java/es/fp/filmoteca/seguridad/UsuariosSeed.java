package es.fp.filmoteca.seguridad;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UsuariosSeed implements ApplicationRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${filmoteca.usuarios.password}")
    private String passwordInicial;

    @Override
    public void run(ApplicationArguments args) {
        crearSiFalta("ana", RolUsuario.LECTOR);
        crearSiFalta("leo", RolUsuario.PROGRAMADOR);
    }

    private void crearSiFalta(String username, RolUsuario rol) {
        if (usuarioRepository.findByUsername(username).isPresent()) {
            return;
        }
        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(passwordInicial));
        usuario.setRol(rol);
        usuarioRepository.save(usuario);
    }
}

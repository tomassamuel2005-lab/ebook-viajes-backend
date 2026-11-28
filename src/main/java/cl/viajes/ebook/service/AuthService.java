package cl.viajes.ebook.service;

import cl.viajes.ebook.dto.AuthResponse;
import cl.viajes.ebook.dto.LoginRequest;
import cl.viajes.ebook.dto.RegistroRequest;
import cl.viajes.ebook.model.Usuario;
import cl.viajes.ebook.repository.UsuarioRepository;
import cl.viajes.ebook.security.JwtUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Crea el usuario Administrador por defecto si no existe en MySQL
    @PostConstruct
    public void inicializarAdmin() {
        if (!usuarioRepository.existsByEmail("admin@admin.com")) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setEmail("admin@admin.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol("ROLE_ADMIN");
            usuarioRepository.save(admin);
        }
    }

    public AuthResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }
        Usuario nuevo = new Usuario();
        nuevo.setNombre(request.getNombre());
        nuevo.setEmail(request.getEmail());
        nuevo.setPassword(passwordEncoder.encode(request.getPassword()));
        nuevo.setRol("ROLE_USER");

        Usuario guardado = usuarioRepository.save(nuevo);
        String token = jwtUtil.generarToken(guardado.getEmail(), guardado.getRol());
        return new AuthResponse(token, guardado.getNombre(), guardado.getEmail(), guardado.getRol());
    }

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());
        return new AuthResponse(token, usuario.getNombre(), usuario.getEmail(), usuario.getRol());
    }
}
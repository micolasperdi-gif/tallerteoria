package com.taller.gestionNotas.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taller.gestionNotas.exception.BadRequestException;
import com.taller.gestionNotas.exception.UnauthorizedException;
import com.taller.gestionNotas.model.Usuario;
import com.taller.gestionNotas.repository.EstudianteRepository;
import com.taller.gestionNotas.repository.ProfesorRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final EstudianteRepository eRepo;
    private final ProfesorRepository pRepo;

    public AuthController(EstudianteRepository eRepo, ProfesorRepository pRepo) {
        this.eRepo = eRepo;
        this.pRepo = pRepo;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String,String> body, HttpSession session) {

        String nombre = body.get("nombre");
        String contrasena = body.get("contrasena");

        if (nombre == null || contrasena == null)
            throw new BadRequestException("Nombre y contraseña requeridos");

        Usuario user = eRepo.findByNombre(nombre).orElse(null);
        if (user == null) user = pRepo.findByNombre(nombre).orElse(null);

        if (user == null || !user.getContrasena().equals(contrasena))
            throw new UnauthorizedException("Credenciales inválidas");

        session.setAttribute("usuario", user);
        session.setAttribute("rol", user.getRol());

        return Map.of(
                "message", "ok",
                "rol", user.getRol(),
                "nombre", user.getNombre(),
                "id", user.getId()
        );
    }

    @PostMapping("/logout")
    public Map<String,String> logout(HttpSession session) {
        session.invalidate();
        return Map.of("message","logged out");
    }

    @GetMapping("/me")
public Map<String, Object> obtenerInfoUsuario(HttpSession session) {

    Object usuarioObj = session.getAttribute("usuario");

    if (usuarioObj == null) {
        throw new UnauthorizedException("No hay sesión activa");
    }

    Usuario u = (Usuario) usuarioObj;

    return Map.of(
            "id", u.getId(),
            "nombre", u.getNombre(),
            "correo", u.getCorreo(),
            "rol", u.getRol()
    );
}

}


package com.taller.gestionNotas.aspects;

import java.lang.reflect.Method;
import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import com.taller.gestionNotas.exception.UnauthorizedException;
import com.taller.gestionNotas.model.Usuario;

import jakarta.servlet.http.HttpSession;

@Aspect
@Component
public class SeguridadAspect {

    private final HttpSession session;

    public SeguridadAspect(HttpSession session) {
        this.session = session;
    }

    @Before("@annotation(com.taller.gestionNotas.aspects.RequireRole)")
    public void verificarAcceso(JoinPoint jp) {

        Object usuarioObj = session.getAttribute("usuario");
        Object rolObj = session.getAttribute("rol");

        if (usuarioObj == null || rolObj == null) {
            throw new UnauthorizedException("Debes iniciar sesión");
        }

        String rolEnSesion = rolObj.toString();
        Usuario usuario = (Usuario) usuarioObj;

        Method metodo = ((MethodSignature) jp.getSignature()).getMethod();
        RequireRole req = metodo.getAnnotation(RequireRole.class);

        if (req == null) {
            req = metodo.getDeclaringClass().getAnnotation(RequireRole.class);
        }

        if (req == null) return;

        boolean permitido = Arrays.stream(req.value())
                .anyMatch(r -> r.equalsIgnoreCase(rolEnSesion));

        if (!permitido) {
            registrarIntentoNoAutorizado(jp, rolEnSesion);
            throw new UnauthorizedException("No tienes permisos para este recurso");
        }

        if (rolEnSesion.equalsIgnoreCase("Alumno")) {

            String httpMethod = metodo.getName().toLowerCase();
            if (!(httpMethod.startsWith("get") || httpMethod.equals("listar") || httpMethod.equals("promedio"))) {
                throw new UnauthorizedException("Un alumno solo puede consultar información (GET)");
            }

            Object[] args = jp.getArgs();
            for (Object arg : args) {
                if (arg instanceof Long estudianteId) {
                    if (!usuario.getId().equals(estudianteId)) {
                        registrarIntentoNoAutorizado(jp, rolEnSesion);
                        throw new UnauthorizedException("Solo puedes consultar tus propias notas");
                    }
                }
            }
        }
    }

    private void registrarIntentoNoAutorizado(JoinPoint jp, String rol) {
        System.err.println("⚠ Intento NO autorizado:");
        System.err.println(" - Rol: " + rol);
        System.err.println(" - Método: " + jp.getSignature());
        System.err.println(" - Args: " + Arrays.toString(jp.getArgs()));
    }

    @AfterThrowing(pointcut = "within(com.taller.gestionNotas.controller..*)", throwing = "ex")
    public void registrarExcepcion(Exception ex) {
        System.err.println("❌ Excepción interceptada por AOP: " + ex.getMessage());
    }
}

package com.taller.gestionNotas.aspects;

import java.util.Arrays;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.taller.gestionNotas.exception.UnauthorizedException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod hm)) return true; // recurso estático u otro

        RequireRole rr = hm.getMethodAnnotation(RequireRole.class);
        if (rr == null) rr = hm.getBeanType().getAnnotation(RequireRole.class);

        if (rr == null) return true; // no se requiere rol para este método

        HttpSession session = request.getSession(false);
        if (session == null) throw new UnauthorizedException("No autenticado");

        Object rol = session.getAttribute("rol");
        if (rol == null) throw new UnauthorizedException("No autenticado");

        String rolStr = rol.toString();

        if (Arrays.stream(rr.value()).anyMatch(r -> r.equals(rolStr))) {
            return true;
        } else {
            throw new UnauthorizedException("Acceso denegado para rol: " + rolStr);
        }
    }
}

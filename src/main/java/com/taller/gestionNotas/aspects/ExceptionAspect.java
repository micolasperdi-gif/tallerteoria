package com.taller.gestionNotas.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionAspect {

    @AfterThrowing(
        pointcut = "within(com.taller.gestionNotas.controller..*)",
        throwing = "ex"
    )
    public void registrarExcepcion(JoinPoint jp, Exception ex) {

        System.err.println("\n================= ⚠ EXCEPCIÓN INTERCEPTADA (AOP) ⚠ =================");

        System.err.println("Método: " + jp.getSignature().toShortString());
        System.err.println("Causa: " + ex.getClass().getSimpleName());
        System.err.println("Mensaje: " + ex.getMessage());

        System.err.println("=================================================================\n");
    }
}

package org.example.it211_session13_kiemtradaugio.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class BookServiceAspect {

    @Pointcut("execution(* com.example.library.service.BookService.*(..))")
    public void bookServiceMethods() {}

    @Before("bookServiceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("AOP [BEFORE] Executing method: {}() with arguments: {}",
                joinPoint.getSignature().getName(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "bookServiceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("AOP [AFTER RETURNING] Method {}() returned: {}",
                joinPoint.getSignature().getName(), result);
    }

    @AfterThrowing(pointcut = "bookServiceMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        log.error("AOP [AFTER THROWING] Method {}() threw exception: {}",
                joinPoint.getSignature().getName(), ex.getMessage());
    }
}
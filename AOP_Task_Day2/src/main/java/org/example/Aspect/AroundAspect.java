package org.example.Aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AroundAspect {

    @Around("execution(* org.example.Service.*.*(..))")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        IO.println("Hello I am Log Around (Before)");
        Object res;
        try {
            res = pjp.proceed();
        } finally {
            IO.println("Hello I am Log Around (After Finally)");
        }
        IO.println("Hello I am Log Around (After Returning)");
        return res;
    }
}

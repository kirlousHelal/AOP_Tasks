package org.example.Aspect;

import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AfterThrowingAspect {


    @AfterThrowing(pointcut = "execution(* org.example.Service.*.*(..))", throwing = "ex")
    public void logAfterThrow(Exception ex) {
        IO.println("Hello I am Logging After Throwing");
        IO.println("The Message Of the Exception: " + ex.getMessage());
    }
}

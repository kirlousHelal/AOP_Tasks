package org.example.Aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class BeforeAspect {

    @Before("execution(* org.example.Service.*.*(..))")
    public  void logBefore()
    {
        IO.println("Hello I am Logging Before");
    }
}

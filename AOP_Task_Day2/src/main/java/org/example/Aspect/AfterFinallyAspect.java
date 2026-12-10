package org.example.Aspect;


import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AfterFinallyAspect {

    @After("execution(* org.exapmle.Service.*.*(..))")
    public void logAfterFinally()
    {
        IO.println("Hello I am After Finally");
    }

}

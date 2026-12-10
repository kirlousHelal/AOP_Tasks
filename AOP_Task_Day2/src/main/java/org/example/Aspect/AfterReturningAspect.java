package org.example.Aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class AfterReturningAspect {

    @AfterReturning(pointcut = "execution(* org.example.Service.*.*(..))",returning = "result")
    public void logAfter(Object result)
    {
        IO.println("Hello I am Logging After Returning");
        IO.println("Return Result is: "+ result);
    }
}

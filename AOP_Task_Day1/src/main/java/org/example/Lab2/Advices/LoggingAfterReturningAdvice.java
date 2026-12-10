package org.example.Lab2.Advices;

import org.jspecify.annotations.Nullable;
import org.springframework.aop.AfterReturningAdvice;

import java.lang.reflect.Method;

public class LoggingAfterReturningAdvice implements AfterReturningAdvice {
    @Override
    public void afterReturning(@Nullable Object returnValue, Method method, @Nullable Object[] args, @Nullable Object target) throws Throwable {
        IO.println("Hello the Method Name is: " + method.getName() + "The Args are: " + args.toString());
        IO.println("I am After Advice");
    }
}

package org.example.Lab2.Advices;

import org.jspecify.annotations.Nullable;
import org.springframework.aop.MethodBeforeAdvice;

import java.lang.reflect.Method;

public class LoggingBeforeAdvice implements MethodBeforeAdvice {
    @Override
    public void before(Method method, @Nullable Object[] args, @Nullable Object target) throws Throwable {
        IO.println("Hello the Method Name is: " + method.getName() + "The Args are: " + args.toString());
        IO.println("I am Before Advice");
    }
}

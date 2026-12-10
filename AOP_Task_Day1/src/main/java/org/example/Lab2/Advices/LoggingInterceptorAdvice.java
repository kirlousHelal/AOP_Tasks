package org.example.Lab2.Advices;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.jspecify.annotations.Nullable;

public class LoggingInterceptorAdvice implements MethodInterceptor {
    @Override
    public @Nullable Object invoke(MethodInvocation invocation) throws Throwable {
        IO.println("I am Interceptor Advice (Before)");
        Object res = null;
        try {
            res = invocation.proceed();
        } finally {
            IO.println("I am Interceptor Advice (After Finally)");
        }
        IO.println("I am Interceptor Advice (After Returning)");
        return res;
    }
}

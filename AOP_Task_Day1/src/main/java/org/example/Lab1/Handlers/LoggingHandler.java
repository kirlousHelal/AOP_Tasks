package org.example.Lab1.Handlers;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class LoggingHandler implements InvocationHandler {

    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object o, Method method, Object[] objects) throws Throwable {

        IO.println("Log Calling..." + method.getName());
        Object result = method.invoke(target, objects);
        IO.println("Log Finished.." + method.getName());
        return result;
    }


}

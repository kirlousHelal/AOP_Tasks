package org.example.Lab2.Advices;

import org.springframework.aop.ThrowsAdvice;

public class LoggingThrowAdvice implements ThrowsAdvice {

    //    void doException(Method method, @Nullable Object[] args, @Nullable Object target) throws Throwable {
//        IO.println("Hello the Method Name is: " + method.getName() + "The Args are: " + args.toString());
//        IO.println("I am Before Advice");
//    }
    public void afterThrowing(Exception ex) {
        IO.println("Exception occurred: " + ex.getMessage());
    }
}

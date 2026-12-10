package org.example.Aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CachingAspect {

    @Before("@annotation(org.example.Annotations.CacheableAnnotation)")
    public void cacheBefore() {
        IO.println("I am Caching Aspect (Before)");
    }


    @AfterReturning("@annotation(org.example.Annotations.CacheableAnnotation)")
    public void cacheAfterReturning() {
        IO.println("I am Caching Aspect (After Returning)");
    }

    @Around("@annotation(org.example.Annotations.CacheableAnnotation)")
    public Object cacheAround(ProceedingJoinPoint pjp) throws Throwable {
        Object res = null;
        IO.println("I am Caching Aspect (Around (Before) )");
        try {
            res = pjp.proceed();
        } finally {
            IO.println("I am Caching Aspect (Around (After Finally) )");
        }
        IO.println("I am Caching Aspect (Around (After Returning) )");

        return res;
    }

}

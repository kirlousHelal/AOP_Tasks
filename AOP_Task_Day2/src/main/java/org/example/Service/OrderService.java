package org.example.Service;

import org.example.Annotations.CacheableAnnotation;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public OrderService() {

    }

    public void createOrder() {
        IO.println("Hello I am Creating Order");
    }


    public void cancelOrder() {
        IO.println("Hello I am Cancelling Order");
    }

    @CacheableAnnotation
    public void cacheOrder()
    {
        IO.println("Hello I am Caching Order");
    }


    public void cacheOrderInvocation()
    {
        cacheOrder();
        IO.println("Hello I am cache Order Invocation");
    }

}

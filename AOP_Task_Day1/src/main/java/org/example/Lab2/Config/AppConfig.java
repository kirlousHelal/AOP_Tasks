package org.example.Lab2.Config;

import org.example.Lab2.Advices.LoggingBeforeAdvice;
import org.example.Lab2.Service.InventoryServiceImpl;
import org.springframework.aop.MethodBeforeAdvice;
import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public InventoryServiceImpl inventoryServiceTarget() {
        return new InventoryServiceImpl();
    }

    @Bean
    public MethodBeforeAdvice LoggingBeforeAdviceBean() {
        return new LoggingBeforeAdvice();
    }

    public ProxyFactoryBean inventoryService() {
        ProxyFactoryBean factoryBean = new ProxyFactoryBean();

        factoryBean.setTarget(inventoryServiceTarget());
        factoryBean.setInterceptorNames("LoggingBeforeAdviceBean");

        return factoryBean;
    }

}

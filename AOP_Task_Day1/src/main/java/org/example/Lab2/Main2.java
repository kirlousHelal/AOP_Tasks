import org.example.Lab2.Advices.LoggingAfterReturningAdvice;
import org.example.Lab2.Advices.LoggingBeforeAdvice;
import org.example.Lab2.Advices.LoggingInterceptorAdvice;
import org.example.Lab2.Advices.LoggingThrowAdvice;
import org.example.Lab2.Interfaces.InventoryService;
import org.example.Lab2.Service.InventoryServiceImpl;
import org.springframework.aop.Advisor;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.NameMatchMethodPointcut;

void main() {
    InventoryService real = new InventoryServiceImpl();

    ProxyFactory factory = new ProxyFactory(real);
    factory.addAdvice(new LoggingAfterReturningAdvice());
    factory.addAdvice(new LoggingBeforeAdvice());
    factory.addAdvice(new LoggingInterceptorAdvice());
    factory.addAdvice(new LoggingThrowAdvice());

    InventoryService proxy = (InventoryService) factory.getProxy();

    proxy.checkStock("Kiro Helal");

    proxy.reserveStock("Good Bye", 50);


//    Bouns

    NameMatchMethodPointcut pointCut = new NameMatchMethodPointcut();

    pointCut.setMappedName("reserveStock,");

    Advisor advisor = new DefaultPointcutAdvisor(pointCut, new LoggingBeforeAdvice());

    ProxyFactory factory2 = new ProxyFactory(real);

    factory2.addAdvisor(advisor);

    InventoryService proxy2 = (InventoryService) factory2.getProxy();

    proxy.checkStock("Kiro Helal");

    proxy.reserveStock("Good Bye", 50);

}

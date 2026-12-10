import org.example.Config.AppConfig;
import org.example.Service.OrderService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

void main() {

    var context = new AnnotationConfigApplicationContext(AppConfig.class);

    OrderService orderService = context.getBean(OrderService.class);

    IO.println("Order Service: " + orderService);
    IO.println("Order Service Get Class: " + orderService.getClass());
    IO.println("-----------------------------------------------------");
    orderService.createOrder();
    IO.println("-----------------------------------------------------");
    orderService.cancelOrder();
    IO.println("-----------------------------------------------------");
    orderService.cacheOrder();
    IO.println("-----------------------------------------------------");

}

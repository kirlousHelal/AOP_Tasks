import org.example.Lab1.Handlers.LoggingHandler;
import org.example.Lab1.Interfaces.NotificationService;
import org.example.Lab1.Services.NotificationServiceImpl;

import java.lang.reflect.Proxy;

void main() {
    /// Lab 1
    NotificationService real = new NotificationServiceImpl();
    NotificationService proxy = (NotificationService) Proxy.newProxyInstance(
            NotificationService.class.getClassLoader(),
            new Class[]{NotificationService.class},
            new LoggingHandler(real)
    );


    proxy.sendEmail("David", "Hello My Name Is Kiro");
    proxy.sendSms("David", "Hello My Name Is Kiro");


}

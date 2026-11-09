import java.util.List;

public class Main {

    public static void main(String[] args) {
        // WE are the "container": we create the objects and connect them

        Notifier email = new EmailNotifier();
        SmsNotifier smsNotifier = new SmsNotifier();

        NotificationStrategyPattern notificationStrategyPattern = new NotificationStrategyPattern(List.of(new EmailNotifier(), new SmsNotifier()));

        Notifier sms = notificationStrategyPattern.getNotifier("SMS");

        sms.send("");

        OrderService emailOrders = new OrderService(email);
        emailOrders.placeOrder("Laptop");

        SmsNotifier smsNotifier = new SmsNotifier();

        OrderService smsOrders = new OrderService(smsNotifier);
        smsOrders.placeOrder("Mouse");

        // Extra: the same OrderService, with a fake notifier
        FakeNotifier fake = new FakeNotifier();

        OrderService testOrders = new OrderService(fake);
        testOrders.placeOrder("Keyboard");
        System.out.println("Messages sent: " + fake.getSentCount());
    }
}

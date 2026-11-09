public class SmsNotifier implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("[SMS] " + message);
    }

    @Override
    public String type() {
        return "SMS";
    }
}

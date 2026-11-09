import java.util.List;

public class NotificationStrategyPattern {

    private final List<Notifier> notifierList;

    public NotificationStrategyPattern(List<Notifier> notifierList) {
        this.notifierList = notifierList;
    }


    Notifier getNotifier(String type) {
        if("SMS".equalsIgnoreCase(type)) {
            return notifierList.stream()
                    .filter(n -> n.type().equals(type))
                    .findFirst().orElse(null);


        }

        if("EMAIL".equalsIgnoreCase(type)) {
            return notifierList.stream()
                    .filter(n -> n.type().equals(type))
                    .findFirst().orElse(null);


        }

        return null;
    }



}

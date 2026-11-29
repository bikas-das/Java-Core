package pattern.pkg;

import java.util.ArrayList;
import java.util.List;

interface Subscriber {
    void update(String message);
}

class User implements Subscriber {

    private final String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " : " + message);
    }
}

class NotificationPublisher {
    private final List<Subscriber> subscriberList = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        subscriberList.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscriberList.remove(subscriber);
    }

    public void notifySubscribers(String message) {
        for (Subscriber subscriber : subscriberList) {
            subscriber.update(message);
        }
    }
}

public class Test_1 {
    public static void main(String[] args) {

        //create usbscribers
        Subscriber user1 = new User("bob");
        Subscriber user2 = new User("surya");
        Subscriber user3 = new User("hari");
        Subscriber user4 = new User("ammit");

        NotificationPublisher notificationPublisher = new NotificationPublisher();

        //register subscribers
        notificationPublisher.subscribe(user1);
        notificationPublisher.subscribe(user2);
        notificationPublisher.subscribe(user3);
        notificationPublisher.subscribe(user4);

        System.out.println("--------broadcast 1st meessage ----------------");
        notificationPublisher.notifySubscribers("new video uploaded!");

        // unsubscribe one guy

        notificationPublisher.unsubscribe(user3);

        System.out.println("--------broadcast 1st message ----------------");
        notificationPublisher.notifySubscribers("starting live stream soon!");


    }
}

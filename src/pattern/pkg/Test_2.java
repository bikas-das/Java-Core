package pattern.pkg;

import java.util.ArrayList;
import java.util.List;

interface CommonSubscription {
    public void subscrib(String messsage);
}

class EmailClient implements CommonSubscription {

    private final String emailId;

    public EmailClient(String emailId) {
        this.emailId = emailId;
    }

    @Override
    public void subscrib(String messsage) {
        System.out.println(emailId + " : " + messsage);
    }
}

class WhatsAppClient implements CommonSubscription {

    private final long mobileNo;

    public WhatsAppClient(long mobileNo) {
        this.mobileNo = mobileNo;
    }

    @Override
    public void subscrib(String messsage) {
        System.out.println(mobileNo + " : " + messsage);

    }
}

class MicrosoftClient implements CommonSubscription {

    private final String outlookMall;

    public MicrosoftClient(String outlookMall) {
        this.outlookMall = outlookMall;
    }

    @Override
    public void subscrib(String messsage) {
        System.out.println(outlookMall + " : " + messsage);

    }
}

class PubliserSerevic {
    private final List<CommonSubscription> subscriberList = new ArrayList<>();

    public void subscribe(CommonSubscription subscriber) {
        subscriberList.add(subscriber);
    }

    public void unsubscribe(CommonSubscription subscriber) {
        subscriberList.remove(subscriber);
    }

    public void broadCastToAll(String messsage) {
        for (CommonSubscription subscriber : subscriberList) {
            subscriber.subscrib(messsage);
        }
    }

}

public class Test_2 {
    public static void main(String[] args) {

        PubliserSerevic pubiser = new PubliserSerevic();

        CommonSubscription client1 = new EmailClient("tesstusser552@gmail.com");
        pubiser.subscribe(client1);

        CommonSubscription client2 = new WhatsAppClient(88908988);
        pubiser.subscribe(client2);

        CommonSubscription client3 = new MicrosoftClient("tesstusser552@outlook.com");
        pubiser.subscribe(client3);

        pubiser.broadCastToAll("hi all");
        System.out.println("-----------------");

        pubiser.unsubscribe(client2);

        pubiser.broadCastToAll("welcome");

    }
}


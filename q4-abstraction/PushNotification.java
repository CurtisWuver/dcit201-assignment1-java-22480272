/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 4: Abstraction - PushNotification
 */

public class PushNotification extends Notification{

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if(r == null){
            return false;
        }
        return r.startsWith("tok_") && r.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}

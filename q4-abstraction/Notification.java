/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 4: Abstraction
 */

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if(!isValidRecipient()){
            return getChannel() + " failed: invalid recipient " + recipient;
        }
        String preview = this.message.length() > 30 ? this.message.substring(0, 30) + "..." : this.message;
        return getChannel() + " to " + recipient + ": " + preview + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}

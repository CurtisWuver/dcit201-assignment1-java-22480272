/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 4: Abstraction - SmsNotification
 */

public class SmsNotification extends Notification implements Schedulable{

    private static final double COST_PER_BLOCK = 0.05;
    private static final int BLOCK_SIZE = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int blocks = (this.getMessage().length() + BLOCK_SIZE - 1) / BLOCK_SIZE;
        double cost = blocks * COST_PER_BLOCK;
        return cost;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}

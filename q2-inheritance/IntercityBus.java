/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 2: Inheritance - IntercityBus
 */

public class IntercityBus extends Vehicle{

    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}

/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 3: Polymorphism - HourlyEmployee
 */

public class HourlyEmployee extends Employee{

    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        int normalHours = Math.min(hoursWorked, 160);
        int extraHours = Math.max(hoursWorked - 160, 0);
        double normalPay = normalHours * hourlyRate;
        double overtimePay = extraHours * hourlyRate * 1.5;
        return normalPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}

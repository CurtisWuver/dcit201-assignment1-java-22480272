/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 3: Polymorphism - Payroll
 */

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if(e instanceof HourlyEmployee h){
            return h.getName() + " is hourly and worked " + h.getHoursWorked() + " hours";
        }  else if(e instanceof CommissionEmployee c){
            return c.getName() + " is on commission and sold GHS " + c.getSalesTotal() + " worth of goods";
        }  else{
            return e.getName() + " is on a fixed amount";
        }
    }
}

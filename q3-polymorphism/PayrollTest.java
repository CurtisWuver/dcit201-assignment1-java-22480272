/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 3: Polymorphism - test program
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Nana Adjei", "SAL741", 4800.00);
        staff[1] = new HourlyEmployee("Efua Asante", "HE583", 18.00, 172);
        staff[2] = new CommissionEmployee("Sadia Yakubu", "CE290", 1500.00, 42000.00, 0.06);
        staff[3] = new Intern("Joel Tetteh", "IN614");

        System.out.println("Staff list:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }
        System.out.println();

        double total = Payroll.totalPayroll(staff);
        System.out.println("Total payroll: GHS " + total);
        System.out.println();

        System.out.println("Bonus for Sadia Yakubu:");
        System.out.println("10 percent bonus: GHS " + Payroll.calculateBonus(staff[2]));
        System.out.println("7.5 percent bonus: GHS " + Payroll.calculateBonus(staff[2], 7.5));
        System.out.println();

        System.out.println("Description of each staff:");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}

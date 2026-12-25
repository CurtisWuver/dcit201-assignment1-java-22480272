/*
 * Name: Curtis Kafui Wuver
 * Student ID: 22480272
 * Question 4: Abstraction - test program
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your results are ready. Log in to the portal to view them."));
        service.add(new SmsNotification("0209876543",
                "Dear student, the Faculty of Science wishes to inform all level 200 students that "
                + "registration for the second semester closes on Friday at 4pm. Please visit the "
                + "academic office if you have not registered yet."));
        service.add(new EmailNotification("ama.mensah@st.ug.edu.gh",
                "Reminder: DCIT 201 lab session moves to Thursday 10am."));
        service.add(new EmailNotification("ama.mensah@stug",
                "This address has no dot after the @ so it is invalid."));
        service.add(new PushNotification("tok_9f3ab2c7d1e4",
                "Assignment 1 is due tonight at 11:59pm."));
        service.add(new PushNotification("tok_12345",
                "This token is too short."));

        System.out.println("Sending all notifications:");
        double totalCost = service.sendAll();
        System.out.println();
        System.out.println("Total cost: GHS " + String.format("%.2f", totalCost));
        System.out.println();

        System.out.println("Scheduling for 2026-12-28 09:00:");
        service.scheduleAll("2026-12-28 09:00");
    }
}

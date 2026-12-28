// Estelle Naa Manko Nuekie Annang
// 22433368
// Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.example.edu.gh", "Your results are ready."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "Quiz opens at 9am."));
        service.add(new SmsNotification("12345", "This one will fail."));
        service.add(new SmsNotification("0209876543",
                "Reminder: all students must complete course registration before Friday. "
                + "Students who fail to register will not be allowed to write the end of "
                + "semester examinations. Contact the faculty office for help."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // 1. Create a student (Blockmate)
        Blockmates harvey = new Blockmates("Harvey", "harvey@example.com");

        // 2. Simulate Session 1: 1:00 PM to 1:30 PM
        LocalDateTime start1 = LocalDateTime.of(2026, 1, 27, 13, 0);
        LocalDateTime end1 = LocalDateTime.of(2026, 1, 27, 13, 30);
        Session s1 = new Session(start1, end1);

        // 3. Simulate Session 2 (Overlap): 1:20 PM to 1:45 PM
        // Notice the student was already "in" at 1:20 PM!
        LocalDateTime start2 = LocalDateTime.of(2026, 1, 27, 13, 20);
        LocalDateTime end2 = LocalDateTime.of(2026, 1, 27, 13, 45);
        Session s2 = new Session(start2, end2);

        // 4. Add sessions to Harvey
        harvey.addSession(s1);
        harvey.addSession(s2);

        // 5. Calculate and Print
        System.out.println("Attendance Report for: " + harvey.getName());
        System.out.println("Total Unique Minutes: " + harvey.calculateTotalUniqueMinutes());
    }
}
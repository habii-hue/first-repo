import java.util.ArrayList;
import java.util.List;
import java.time.Duration;

public class Blockmates {

    private String strName;
    private String strEmail;
    private List<Session> sessions;

    public Blockmates(String strName, String strEmail) {

        this.strName = strName;
        this.strEmail = strEmail;
        this.sessions = new ArrayList<>();

    }

    public void addSession(Session session) {

        this.sessions.add(session);

    }

    public String getName() { return strName; }
    public List<Session> getSessions() { return sessions; }

    public long calculateTotalUniqueMinutes() {
        if (sessions.isEmpty()) return 0;

        // 1. Sort sessions by start time so we can check for overlaps
        sessions.sort((a, b) -> a.getStartTime().compareTo(b.getStartTime()));

        long totalMinutes = 0;
        var currentStart = sessions.get(0).getStartTime();
        var currentEnd = sessions.get(0).getEndTime();

        for (int i = 1; i < sessions.size(); i++) {
            Session next = sessions.get(i);
            if (next.getStartTime().isBefore(currentEnd)) {
                // Overlap: Extend the end time if the next session lasts longer
                if (next.getEndTime().isAfter(currentEnd)) {
                    currentEnd = next.getEndTime();
                }
            } else {
                // Gap: Add the completed interval and start a new one
                totalMinutes += Duration.between(currentStart, currentEnd).toMinutes();
                currentStart = next.getStartTime();
                currentEnd = next.getEndTime();
            }
        }
        // Add the final interval
        totalMinutes += Duration.between(currentStart, currentEnd).toMinutes();
        return totalMinutes;
    }

}
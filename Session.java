import java.time.LocalDateTime;
import java.time.Duration;

public class Session {

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Session(LocalDateTime startTime, LocalDateTime endTime) {

        this.startTime = startTime;
        this.endTime = endTime;

    }

    public long getDurationInMinutes() {

        return Duration.between(startTime, endTime).toMinutes();

    }

    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }

}

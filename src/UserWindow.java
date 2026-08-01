import java.time.LocalDateTime;

public class UserWindow {
    private Long startTime;
    private int requestsCount;
    public int getRequestsCount() {
        return requestsCount;
    }

    public UserWindow(Long startTime, int requestsCount) {
        this.startTime = startTime;
        this.requestsCount = requestsCount;
    }

    public void setRequestsCount(int requestsCount) {
        this.requestsCount = requestsCount;
    }
    public Long getStartTime() {
        return startTime;
    }
    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }
}

import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private static final int LIMIT = 5;
    private static final long WINDOW_DURATION = 10_000;

    private final Map<Integer, UserWindow> limitingTable = new HashMap<>();

    public boolean allowRequest(UserREQUEST request) {

        long currentTime = System.currentTimeMillis();
        int userId = request.getRequestId();

        UserWindow window = limitingTable.get(userId);
        if (window == null) {
            limitingTable.put(userId,new UserWindow(currentTime,1));
            return true;
        }
        if (currentTime-window.getStartTime()>=WINDOW_DURATION) {
            window.setStartTime(currentTime);
            window.setRequestsCount(1);

            return true;
        }
        if (window.getRequestsCount()<LIMIT) {
            window.setRequestsCount(window.getRequestsCount()+1);
            return true;
        }
        return false;
    }
}
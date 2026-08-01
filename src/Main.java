import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        UserREQUEST userREQUEST = new UserREQUEST();
        userREQUEST.setRequestId(1);
        userREQUEST.setRequestUser("Jay");
        ExecutorService executor = Executors.newFixedThreadPool(100);
        RateLimiter rateLimiter = new RateLimiter();
        for(int i=1;i<100;i++){
            final int requestnum = i;
            executor.submit(()-> {
                boolean res = rateLimiter.allowRequest(userREQUEST);
                System.out.println("Thread: "+ Thread.currentThread().getName() + "Request number: "+requestnum + "Allowed : " +res);
            });
        }
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}

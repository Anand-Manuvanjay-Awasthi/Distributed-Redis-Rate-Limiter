public class Main {
    public static void main(String[] args) {
        UserREQUEST userREQUEST = new UserREQUEST();
        userREQUEST.setRequestId(1);
        userREQUEST.setRequestUser("Jay");

        RateLimiter rateLimiter = new RateLimiter();
        for(int i=0;i<6;i++){
            boolean res = rateLimiter.allowRequest(userREQUEST);
            System.out.println(res);
        }
    }
}

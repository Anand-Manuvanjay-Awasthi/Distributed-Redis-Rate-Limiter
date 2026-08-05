package org.example.distributedredisratelimiter;

import org.example.distributedredisratelimiter.Entity.UserReq;
import org.example.distributedredisratelimiter.service.RateLimiterWithoutLua;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class DistributedRedisRateLimiterApplicationTests {
    @Autowired
    private RateLimiterWithoutLua rateLimiterWithoutLua;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Test
    void contextLoads() {
    }
    @Test
    public void benchmarkTest() throws InterruptedException {
        redisTemplate.delete("rate-limiter:1");
        ExecutorService executorService = Executors.newFixedThreadPool(100);
        UserReq userReq = new UserReq();
        userReq.setReqName("1");
        System.out.println(userReq.getReqName());
        for(int i=1;i<100;i++){
            final int requestNum=i;
            executorService.submit(()->{
                boolean res = rateLimiterWithoutLua.allowReq(String.valueOf(userReq.getReqName()));
                System.out.println("Thread: "+ Thread.currentThread().getName() + "Request number: "+requestNum + "Allowed : " +res);
            });
        }
        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
    }
}

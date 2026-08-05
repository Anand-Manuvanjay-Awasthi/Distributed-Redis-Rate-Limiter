package org.example.distributedredisratelimiter.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.types.Expiration;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimiterWithoutLua {
    private final StringRedisTemplate redisTemplate;
    private final long DURATION = 10_000;
    private final int LIMIT=5;
    public RateLimiterWithoutLua(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    public boolean allowReq(String reqName){

        //GET
        String count = redisTemplate.opsForValue().get(reqName);
        System.out.println("Request key = " + reqName);
        System.out.println("Count = " + count);
        //if null, SET 1
        if(count==null){
            redisTemplate.opsForValue().set(reqName, String.valueOf(1));
            redisTemplate.expire(reqName, Duration.ofMillis(DURATION));
            System.out.println(
                    "After SET = " +
                            redisTemplate.opsForValue().get(reqName)
            );
            return true;
        }

        else{
            if(Integer.parseInt(count)<=LIMIT){
                redisTemplate.opsForValue().increment(reqName);
                return true;
            }
        }
        return false;
    }
}

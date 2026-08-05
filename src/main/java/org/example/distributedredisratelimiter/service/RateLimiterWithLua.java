package org.example.distributedredisratelimiter.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Collections;

@Service
public class RateLimiterWithLua {

    private static final String KEY_PREFIX = "rate-limiter:fixed-window:";

    private final StringRedisTemplate stringRedisTemplate;
    private final RedisScript<Long> rateLimiterScript;

    public RateLimiterWithLua(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;

        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("lua/rateLimiter.lua"));
        script.setResultType(Long.class);
        this.rateLimiterScript = script;
    }

    public boolean allowRequest(String userId, int requestLimit, Duration windowDuration) {
        validateInputs(userId, requestLimit, windowDuration);

        Long result = stringRedisTemplate.execute(
                rateLimiterScript,
                Collections.singletonList(KEY_PREFIX + userId),
                String.valueOf(requestLimit),
                String.valueOf(windowDuration.toMillis())
        );

        return Long.valueOf(1L).equals(result);
    }

    private void validateInputs(String userId, int requestLimit, Duration windowDuration) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId must not be blank");
        }
        if (requestLimit <= 0) {
            throw new IllegalArgumentException("requestLimit must be greater than zero");
        }
        if (windowDuration == null || windowDuration.isZero() || windowDuration.isNegative()
                || windowDuration.toMillis() <= 0) {
            throw new IllegalArgumentException("windowDuration must be greater than zero");
        }
    }
}

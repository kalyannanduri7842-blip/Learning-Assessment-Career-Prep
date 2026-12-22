package com.skillforge.validation;

import com.skillforge.exception.SkillForgeExceptions.TooManyRequestsException;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class AuthRateLimiter {
    private static final int MAX_REQUESTS_PER_MINUTE = 60;
    private final ConcurrentHashMap<String, Deque<Long>> buckets = new ConcurrentHashMap<>();

    public void checkLimit(String key) {
        long now = Instant.now().toEpochMilli();
        long cutoff = now - 60_000L;
        Deque<Long> q = buckets.computeIfAbsent(key, k -> new ArrayDeque<>());
        synchronized (q) {
            while (!q.isEmpty() && q.peekFirst() < cutoff) {
                q.pollFirst();
            }
            if (q.size() >= MAX_REQUESTS_PER_MINUTE) {
                throw new TooManyRequestsException("Too many authentication requests; retry after 60 seconds");
            }
            q.addLast(now);
        }
    }
}

package com.inquisitivebuilder.Portfolio.message;
import com.inquisitivebuilder.Portfolio.common.RateLimitException;
import java.time.*; import java.util.concurrent.*; import org.springframework.stereotype.Component;

@Component
class ContactRateLimiter {
 private static final int LIMIT = 5; private static final Duration WINDOW = Duration.ofHours(1);
 private final ConcurrentMap<String, Window> windows = new ConcurrentHashMap<>();
 void check(String key) { var now=Instant.now(); windows.compute(key,(ignored,current)->{if(current==null||current.startedAt.plus(WINDOW).isBefore(now))return new Window(now,1);if(current.count>=LIMIT)throw new RateLimitException();return new Window(current.startedAt,current.count+1);}); }
 private record Window(Instant startedAt,int count) {}
}

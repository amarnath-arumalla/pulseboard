package com.pulseboard.probe;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of(
            "status", "UP",
            "service", "probe-service",
            "timestamp", LocalDateTime.now().toString(),
            "message", "PulseBoard probe is alive!"
        );
    }
}
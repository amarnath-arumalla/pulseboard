package com.pulseboard.ingestion;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/v1/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private static final String DEMO_API_KEY = "demo-key-shopfast";
    private static final String DEMO_TENANT = "shopfast";

    private final IngestionService ingestionService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> ingest(
            @RequestHeader(value = "X-API-Key", required = false) String apiKey,
            @Valid @RequestBody IngestRequest request) {

        String tenantId = resolveTenant(apiKey);

        Event saved = ingestionService.ingest(tenantId, request);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(Map.of(
                "id", saved.getId(),
                "tenantId", saved.getTenantId(),
                "type", saved.getType(),
                "timestamp", saved.getTimestamp().toString(),
                "status", "accepted"
        ));
    }

    private String resolveTenant(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalArgumentException("Missing X-API-Key header");
        }
        if (!DEMO_API_KEY.equals(apiKey)) {
            throw new IllegalArgumentException("Invalid API key");
        }
        return DEMO_TENANT;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        log.warn("Bad request: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", ex.getMessage()));
    }
}
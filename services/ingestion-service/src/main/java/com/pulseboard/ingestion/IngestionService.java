package com.pulseboard.ingestion;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@Slf4j
@RequiredArgsConstructor
public class IngestionService {

    private final EventRepository eventRepository;
    private final KafkaTemplate<String, Event> kafkaTemplate;

    @Value("${pulseboard.kafka.topic.raw-events}")
    private String rawEventsTopic;

    public Event ingest(String tenantId, IngestRequest request) {

        Event event = Event.builder()
                .tenantId(tenantId)
                .type(request.getType())
                .userId(request.getUserId())
                .timestamp(Instant.now())
                .payload(request.getPayload())
                .build();

        Event saved = eventRepository.save(event);
        log.info("Saved event id={} type={} tenant={}", saved.getId(), saved.getType(), saved.getTenantId());

        kafkaTemplate.send(rawEventsTopic, tenantId, saved);
        log.info("Published event id={} to topic={}", saved.getId(), rawEventsTopic);

        return saved;
    }
}
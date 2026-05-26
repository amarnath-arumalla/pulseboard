package com.pulseboard.ingestion;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface EventRepository extends MongoRepository<Event, String> {

    List<Event> findByTenantIdOrderByTimestampDesc(String tenantId);

    List<Event> findByTenantIdAndTypeOrderByTimestampDesc(String tenantId, String type);

    long countByTenantIdAndTimestampAfter(String tenantId, Instant since);
}
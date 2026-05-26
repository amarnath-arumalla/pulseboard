package com.pulseboard.ingestion;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class IngestRequest {

    @NotBlank(message = "Event type is required")
    private String type;

    @NotBlank(message = "User ID is required")
    private String userId;

    private Map<String, Object> payload;
}
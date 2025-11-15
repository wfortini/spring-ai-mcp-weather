package com.weather.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Properties(@JsonProperty("event") String event, @JsonProperty("areaDesc") String areaDesc,
                         @JsonProperty("severity") String severity, @JsonProperty("description") String description,
                         @JsonProperty("instruction") String instruction) {
}

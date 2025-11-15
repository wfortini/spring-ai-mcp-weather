package com.weather.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Feature(@JsonProperty("properties") Properties properties) {
}

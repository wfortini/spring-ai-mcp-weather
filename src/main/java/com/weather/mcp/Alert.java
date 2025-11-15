package com.weather.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Alert(@JsonProperty("features") List<Feature> features) {
}

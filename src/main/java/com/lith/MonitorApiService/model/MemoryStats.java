package com.lith.MonitorApiService.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MemoryStats(
        @JsonProperty("total")
        Long total,

        @JsonProperty("used")
        Long used
) {}
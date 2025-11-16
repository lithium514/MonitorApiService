package com.lith.MonitorApiService.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProcessStats(
        @JsonProperty("total")
        Integer total,

        @JsonProperty("running")
        Integer running,

        @JsonProperty("sleeping")
        Integer sleeping,

        @JsonProperty("zombie")
        Integer zombie
) {}
package com.lith.MonitorApiService.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record NetworkStats(
        @JsonProperty("rx")
        Long rx,

        @JsonProperty("tx")
        Long tx
) {}
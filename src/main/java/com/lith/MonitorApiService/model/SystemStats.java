package com.lith.MonitorApiService.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record SystemStats(
        @JsonProperty("cpu")
        List<Float> cpu,

        @JsonProperty("mem")
        MemoryStats mem,

        @JsonProperty("swap")
        MemoryStats swap,

        @JsonProperty("net")
        Map<String, NetworkStats> net,

        @JsonProperty("proc")
        ProcessStats proc,

        @JsonProperty("timestamp")
        Instant timestamp
) {
    public SystemStats withTimestamp(Instant timestamp) {
        return new SystemStats(cpu, mem, swap, net, proc, timestamp);
    }
}
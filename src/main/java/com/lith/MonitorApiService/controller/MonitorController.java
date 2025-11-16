package com.lith.MonitorApiService.controller;

import com.lith.MonitorApiService.model.SystemStats;
import com.lith.MonitorApiService.service.MonitorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/monitor")
@CrossOrigin(origins = "*")
public class MonitorController {

    private final MonitorService monitorService;

    public MonitorController(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    @PostMapping("/data")
    public ResponseEntity<Map<String, String>> receiveMonitorData(@RequestBody SystemStats stats) {
        monitorService.storeStats(stats);

        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "数据接收成功",
                "timestamp", java.time.Instant.now().toString()
        ));
    }

    @GetMapping("/data/latest")
    public ResponseEntity<SystemStats> getLatestData() {
        SystemStats latestStats = monitorService.getLatestStats();
        if (latestStats == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(latestStats);
    }

    @GetMapping("/data/history")
    public ResponseEntity<List<SystemStats>> getAllData() {
        List<SystemStats> allStats = monitorService.getAllStats();
        if (allStats.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(allStats);
    }

    @GetMapping("/data/recent/{count}")
    public ResponseEntity<List<SystemStats>> getRecentData(@PathVariable int count) {
        if (count <= 0) {
            return ResponseEntity.badRequest().build();
        }

        List<SystemStats> recentStats = monitorService.getRecentStats(count);
        if (recentStats.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(recentStats);
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getServiceStatus() {
        return ResponseEntity.ok(Map.of(
                "status", "running",
                "dataCount", monitorService.getStatsCount(),
                "timestamp", java.time.Instant.now().toString(),
                "service", "MonitorApiService"
        ));
    }

    @DeleteMapping("/data")
    public ResponseEntity<Map<String, String>> clearData() {
        monitorService.clearStats();
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "数据已清空"
        ));
    }
}
package com.lith.MonitorApiService.service;

import com.lith.MonitorApiService.model.SystemStats;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class MonitorService {

    private final List<SystemStats> statsHistory = new CopyOnWriteArrayList<>();
    private static final int MAX_HISTORY_SIZE = 1000;

    public void storeStats(SystemStats stats) {
        SystemStats statsWithTimestamp = stats.withTimestamp(Instant.now());
        statsHistory.add(statsWithTimestamp);

        if (statsHistory.size() > MAX_HISTORY_SIZE) {
            statsHistory.removeFirst();
        }
    }

    public SystemStats getLatestStats() {
        if (statsHistory.isEmpty()) {
            return null;
        }
        return statsHistory.getLast();
    }

    public List<SystemStats> getAllStats() {
        return new ArrayList<>(statsHistory);
    }

    public List<SystemStats> getRecentStats(int count) {
        if (statsHistory.isEmpty()) {
            return Collections.emptyList();
        }

        int startIndex = Math.max(0, statsHistory.size() - count);
        return new ArrayList<>(statsHistory.subList(startIndex, statsHistory.size()));
    }

    public int getStatsCount() {
        return statsHistory.size();
    }

    public void clearStats() {
        statsHistory.clear();
    }
}
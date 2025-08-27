package com.example.controller;

import com.example.entity.StockData;
import com.example.repository.StockDataRepository;
import com.example.service.StockDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stock")
public class StockController {

    @Autowired
    private StockDataRepository stockDataRepository;

    @Autowired
    private StockDataService stockDataService;


    @PostMapping("/fetch")
    public ResponseEntity<Map<String, Object>> triggerFetch() {
        Map<String, Object> response = new HashMap<>();

        try {
            stockDataService.fetchAndSaveDailyStockSummary();
            response.put("success", true);
            response.put("message", "Stock data fetch triggered successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to fetch stock data: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }


    @GetMapping("/latest")
    public ResponseEntity<StockData> getLatestData() {
        Pageable pageable = PageRequest.of(0, 1, Sort.by("recordDatetime").descending());
        List<StockData> latest = stockDataRepository.findAll(pageable).getContent();

        if (!latest.isEmpty()) {
            return ResponseEntity.ok(latest.get(0));
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/recent")
    public ResponseEntity<List<StockData>> getRecentData(@RequestParam(defaultValue = "20") int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by("recordDatetime").descending());
        List<StockData> recent = stockDataRepository.findAll(pageable).getContent();
        return ResponseEntity.ok(recent);
    }


    @GetMapping("/history")
    public ResponseEntity<List<StockData>> getHistoricalData() {
        List<StockData> history = stockDataRepository.findAll(Sort.by("recordDatetime").descending());
        return ResponseEntity.ok(history);
    }


    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> getHealthStatus() {
        Map<String, Object> health = new HashMap<>();

        try {
            long recordCount = stockDataRepository.count();

            health.put("status", "healthy");
            health.put("database_records", recordCount);
            health.put("timestamp", java.time.LocalDateTime.now());

            return ResponseEntity.ok(health);
        } catch (Exception e) {
            health.put("status", "unhealthy");
            health.put("error", e.getMessage());
            health.put("timestamp", java.time.LocalDateTime.now());

            return ResponseEntity.internalServerError().body(health);
        }
    }


    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = new HashMap<>();

        try {
            List<StockData> recent = stockDataRepository.findAll(
                    PageRequest.of(0, 10, Sort.by("recordDatetime").descending())
            ).getContent();

            if (!recent.isEmpty()) {
                double avgGainers = recent.stream().mapToInt(StockData::getNumGainers).average().orElse(0);
                double avgLosers = recent.stream().mapToInt(StockData::getNumLosers).average().orElse(0);

                int maxGainers = recent.stream().mapToInt(StockData::getNumGainers).max().orElse(0);
                int maxLosers = recent.stream().mapToInt(StockData::getNumLosers).max().orElse(0);
                int minGainers = recent.stream().mapToInt(StockData::getNumGainers).min().orElse(0);
                int minLosers = recent.stream().mapToInt(StockData::getNumLosers).min().orElse(0);

                stats.put("recent_records", recent.size());
                stats.put("average_gainers", Math.round(avgGainers * 100.0) / 100.0);
                stats.put("average_losers", Math.round(avgLosers * 100.0) / 100.0);
                stats.put("max_gainers", maxGainers);
                stats.put("max_losers", maxLosers);
                stats.put("min_gainers", minGainers);
                stats.put("min_losers", minLosers);

                StockData latest = recent.get(0);
                stats.put("latest_gainers", latest.getNumGainers());
                stats.put("latest_losers", latest.getNumLosers());
                stats.put("latest_timestamp", latest.getRecordDatetime());
            }

            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            stats.put("error", e.getMessage());
            return ResponseEntity.internalServerError().body(stats);
        }
    }
}

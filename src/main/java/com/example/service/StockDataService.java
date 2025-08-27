package com.example.service;

import com.example.client.FMPClient;
import com.example.dto.MarketSummaryResponse;
import com.example.entity.StockData;
import com.example.repository.StockDataRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class StockDataService {

    private final FMPClient fmpClient;
    private final StockDataRepository stockDataRepository;


    private final String apiKey;

    public StockDataService(
            FMPClient fmpClient,
            StockDataRepository stockDataRepository,
            @Value("${fmp.api.key}") String apiKey
    ) {
        this.fmpClient = fmpClient;
        this.stockDataRepository = stockDataRepository;
        this.apiKey = apiKey;
    }

    public StockData fetchAndSaveDailyStockSummary() {
        List<FMPClient.MarketSummaryResponse> actives;
        try {
            actives = fmpClient.getMarketSummary(apiKey);
        } catch (Exception ex) {
            throw new RuntimeException("FMP call failed", ex);
        }

        if (actives == null) actives = Collections.emptyList();

        System.out.println("Fetched " + actives.size() + " active stocks");
        actives.stream().limit(5).forEach(stock ->
                System.out.println(stock.getSymbol() + " - " + stock.getPrice())
        );

        long gainers = actives.stream().filter(s -> s.getChange() > 0).count();
        long losers  = actives.stream().filter(s -> s.getChange() < 0).count();

        StockData data = new StockData(LocalDateTime.now(), (int) gainers, (int) losers);
        return stockDataRepository.save(data);
    }
}

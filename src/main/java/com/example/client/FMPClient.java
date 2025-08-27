package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "fmpClient", url = "https://financialmodelingprep.com/api/v3")
public interface FMPClient {


    class MarketSummaryResponse {
        private String symbol;
        private double price;
        private double changesPercentage;
        private double change;


        public String getSymbol() { return symbol; }
        public void setSymbol(String symbol) { this.symbol = symbol; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public double getChangesPercentage() { return changesPercentage; }
        public void setChangesPercentage(double changesPercentage) { this.changesPercentage = changesPercentage; }

        public double getChange() { return change; }
        public void setChange(double change) { this.change = change; }
    }


    @GetMapping("/stock_market/actives")
    List<MarketSummaryResponse> getMarketSummary(@RequestParam("apikey") String apiKey);
}

package com.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class MarketSummaryResponse {
    @JsonProperty("mostGainerStock")
    private List<StockInfo> mostGainerStock;

    @JsonProperty("mostLoserStock")
    private List<StockInfo> mostLoserStock;

    public List<StockInfo> getMostGainerStock() {
        return mostGainerStock;
    }

    public List<StockInfo> getMostLoserStock() {
        return mostLoserStock;
    }

    public static class StockInfo {
        private String ticker;
        private String companyName;
        private double price;
        private double changes;


        public String getTicker() { return ticker; }
        public void setTicker(String ticker) { this.ticker = ticker; }

        public String getCompanyName() { return companyName; }
        public void setCompanyName(String companyName) { this.companyName = companyName; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public double getChanges() { return changes; }
        public void setChanges(double changes) { this.changes = changes; }
    }
}

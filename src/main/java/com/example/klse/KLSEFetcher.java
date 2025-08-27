package com.example.klse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;

public class KLSEFetcher {

    private static final String API_KEY = "YOUR_FMP_API_KEY";
    private static final String GAINERS_URL =
            "https://financialmodelingprep.com/api/v3/stock_market/gainers?apikey=" + API_KEY;
    private static final String LOSERS_URL =
            "https://financialmodelingprep.com/api/v3/stock_market/losers?apikey=" + API_KEY;

    public static void main(String[] args) throws Exception {
        int numGainers = fetchCount(GAINERS_URL);
        int numLosers = fetchCount(LOSERS_URL);

        System.out.println("Gainers: " + numGainers + ", Losers: " + numLosers);

        saveToDb(numGainers, numLosers);
    }

    private static int fetchCount(String url) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            try (CloseableHttpResponse response = client.execute(request)) {
                ObjectMapper mapper = new ObjectMapper();
                JsonNode root = mapper.readTree(response.getEntity().getContent());
                return root.size(); // number of objects in JSON array
            }
        }
    }

    private static void saveToDb(int numGainers, int numLosers) throws Exception {
        String url = "jdbc:sqlite:stocks.db"; // Example using SQLite (you can use MySQL/Postgres/etc.)
        try (Connection conn = DriverManager.getConnection(url)) {
            conn.createStatement().execute(
                    "CREATE TABLE IF NOT EXISTS daily_summary (" +
                            "record_datetime TEXT PRIMARY KEY," +
                            "num_gainers INTEGER," +
                            "num_losers INTEGER)"
            );

            String insertSql = "INSERT OR REPLACE INTO daily_summary VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, LocalDateTime.now().toString());
                pstmt.setInt(2, numGainers);
                pstmt.setInt(3, numLosers);
                pstmt.executeUpdate();
            }
        }
    }
}


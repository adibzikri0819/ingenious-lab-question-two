package com.example.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stock_data")
public class StockData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "record_datetime")
    private LocalDateTime recordDatetime;
    
    @Column(name = "num_gainers")
    private Integer numGainers;
    
    @Column(name = "num_losers")
    private Integer numLosers;
    

    public StockData() {}
    
    public StockData(LocalDateTime recordDatetime, Integer numGainers, Integer numLosers) {
        this.recordDatetime = recordDatetime;
        this.numGainers = numGainers;
        this.numLosers = numLosers;
    }
    

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDateTime getRecordDatetime() { return recordDatetime; }
    public void setRecordDatetime(LocalDateTime recordDatetime) { this.recordDatetime = recordDatetime; }
    
    public Integer getNumGainers() { return numGainers; }
    public void setNumGainers(Integer numGainers) { this.numGainers = numGainers; }
    
    public Integer getNumLosers() { return numLosers; }
    public void setNumLosers(Integer numLosers) { this.numLosers = numLosers; }

    @Override
    public String toString() {
        return "StockData{" +
                "id=" + id +
                ", recordDatetime=" + recordDatetime +
                ", numGainers=" + numGainers +
                ", numLosers=" + numLosers +
                '}';
    }
}

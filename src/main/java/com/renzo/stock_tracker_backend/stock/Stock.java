package com.renzo.stock_tracker_backend.stock;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="stocks") @Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Stock {
    @Id
    @Column(length = 12)
    private String symbol;

    private String name;

    @Column(precision = 19, scale = 4)
    private BigDecimal lastPrice;

    private Instant updatedAt;
}

package com.renzo.stock_tracker_backend.alert;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity @Table(name="alerts") @Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Alert {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long userId;

    @Column(nullable=false, length=12)
    private String stockSymbol;

    @Column(nullable=false, length=4)
    private String condition;

    @Column(nullable=false, precision=19, scale=4)
    private BigDecimal threshold;

    @Column(nullable=false)
    private boolean triggered = false;
}

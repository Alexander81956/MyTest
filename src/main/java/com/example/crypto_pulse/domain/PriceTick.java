package com.example.crypto_pulse.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "price_tick",
        indexes = {@Index(name = "idx_price_coin_ts", columnList = "coin_id, ts")})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PriceTick {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "coin_id", nullable = false)
    private Coin coin;

    @Column(nullable = false, columnDefinition = "timestamptz")
    private OffsetDateTime ts;

    @Column(name = "price_usd", nullable = false, precision = 18, scale = 8)
    private BigDecimal priceUsd;
}

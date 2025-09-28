package com.example.crypto_pulse.controller.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record PriceTickDto(
        Long id,
        String symbol,
        BigDecimal priceUsd,
        OffsetDateTime ts
) {}

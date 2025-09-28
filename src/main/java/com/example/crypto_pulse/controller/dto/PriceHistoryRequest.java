package com.example.crypto_pulse.controller.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.OffsetDateTime;

public record PriceHistoryRequest(
        @NotBlank String symbol,
        OffsetDateTime from,
        OffsetDateTime to,
        @Min(0) Integer page,
        @Min(1) Integer size
) {}

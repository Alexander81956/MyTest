package com.example.crypto_pulse.controller;

import com.example.crypto_pulse.domain.Coin;
import com.example.crypto_pulse.domain.PriceTick;
import com.example.crypto_pulse.service.MarketService;
import com.example.crypto_pulse.controller.dto.PriceTickDto; // твой пакет DTO
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MarketController {

    private final MarketService service;

    @PostMapping("/coins")
    public Coin create(@RequestBody Coin coin) {
        return service.createCoin(coin.getSymbol(), coin.getName());
    }

    @GetMapping("/coins")
    public Page<Coin> list(Pageable pageable) {
        return service.listCoins(pageable);
    }

    @PostMapping("/prices")
    public PriceTick addPrice(@RequestBody PriceRequest req) {
        return service.addPrice(req.symbol(), req.priceUsd(), OffsetDateTime.now());
    }

    @GetMapping("/prices/{symbol}")
    public Page<PriceTickDto> history(@PathVariable String symbol,
                                      @RequestParam(required = false)
                                      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime from,
                                      @RequestParam(required = false)
                                      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime to,
                                      Pageable pageable) {
        return service.history(symbol, from, to, pageable);
    }


    public record PriceRequest(String symbol, BigDecimal priceUsd) {}
}

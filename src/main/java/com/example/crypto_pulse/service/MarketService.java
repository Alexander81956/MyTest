package com.example.crypto_pulse.service;

import com.example.crypto_pulse.domain.Coin;
import com.example.crypto_pulse.domain.PriceTick;
import com.example.crypto_pulse.repository.CoinRepository;
import com.example.crypto_pulse.repository.PriceTickRepository;
import com.example.crypto_pulse.controller.dto.PriceTickDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // ВАЖНО: spring-tx

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class MarketService {

    private final CoinRepository coinRepo;
    private final PriceTickRepository tickRepo;

    @Transactional
    public Coin createCoin(String symbol, String name) {
        String sym = symbol.toUpperCase();
        if (coinRepo.existsBySymbol(sym)) {
            throw new IllegalArgumentException("Coin already exists: " + sym);
        }
        Coin coin = Coin.builder()
                .symbol(sym)
                .name(name)
                .build();
        return coinRepo.save(coin);
    }

    public Page<Coin> listCoins(Pageable pageable) {
        return coinRepo.findAll(pageable);
    }

    @Transactional
    public PriceTick addPrice(String symbol, BigDecimal price, OffsetDateTime ts) {
        Coin coin = coinRepo.findBySymbol(symbol.toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Unknown coin: " + symbol));
        PriceTick tick = PriceTick.builder()
                .coin(coin)
                .priceUsd(price)
                .ts(ts == null ? OffsetDateTime.now() : ts)
                .build();
        return tickRepo.save(tick);
    }

    @Transactional(readOnly = true)
    public Page<PriceTickDto> history(String symbol, OffsetDateTime from, OffsetDateTime to, Pageable pageable) {
        Coin coin = coinRepo.findBySymbol(symbol.toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Unknown coin: " + symbol));
        if (from == null) from = OffsetDateTime.now().minusDays(1);
        if (to == null) to = OffsetDateTime.now();

        return tickRepo
                .findByCoinAndTsBetweenOrderByTsDesc(coin, from, to, pageable)
                .map(t -> new PriceTickDto(
                        t.getId(),
                        coin.getSymbol(),   // не триггерим lazy у t.getCoin()
                        t.getPriceUsd(),
                        t.getTs()
                ));
    }
}
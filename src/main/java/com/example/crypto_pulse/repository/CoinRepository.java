package com.example.crypto_pulse.repository;

import com.example.crypto_pulse.domain.Coin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CoinRepository extends JpaRepository<Coin, Long> {
    Optional<Coin> findBySymbol(String symbol);
    boolean existsBySymbol(String symbol);
}

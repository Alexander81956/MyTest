package com.example.crypto_pulse.repository;

import com.example.crypto_pulse.domain.PriceTick;
import com.example.crypto_pulse.domain.Coin;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;

public interface PriceTickRepository extends JpaRepository<PriceTick, Long> {
    Page<PriceTick> findByCoinAndTsBetweenOrderByTsDesc(
            Coin coin,
            OffsetDateTime from,
            OffsetDateTime to,
            Pageable pageable
    );
}

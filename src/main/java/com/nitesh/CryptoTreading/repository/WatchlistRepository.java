package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.Watchlist;
import io.micrometer.common.util.internal.logging.WarnThenDebugLogger;
import org.springframework.boot.autoconfigure.ssl.SslProperties;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistRepository extends JpaRepository<Watchlist,Long> {
    Watchlist findByUserId(Long userId);
}

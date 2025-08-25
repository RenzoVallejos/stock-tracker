package com.renzo.stock_tracker_backend.stock;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StockRepository extends JpaRepository<Stock, String> {}
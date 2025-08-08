package com.example.sales_system.repository;

import com.example.sales_system.entity.SaleTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SaleTransactionRepository extends JpaRepository<SaleTransaction, Long> {
    @Query("SELECT st FROM SaleTransaction st WHERE st.sale.id = :saleId")
    List<SaleTransaction> findBySaleId(@Param("saleId") Long saleId);
}
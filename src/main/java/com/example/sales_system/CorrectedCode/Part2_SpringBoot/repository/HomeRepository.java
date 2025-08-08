package com.example.sales_system.CorrectedCode.Part2_SpringBoot.repository;

import com.example.sales_system.CorrectedCode.Part2_SpringBoot.entity.HomeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeRepository extends JpaRepository<HomeEntity, Long> {
}

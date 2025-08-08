package com.example.sales_system.service;

import com.example.sales_system.entity.AuditLog;
import com.example.sales_system.repository.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    private static final Logger log = LoggerFactory.getLogger(AuditLog.class);

    public void logTransactionUpdate(String operation, Long transactionId,
                                     Integer oldQuantity, Integer newQuantity,
                                     Double oldPrice, Double newPrice) {
        AuditLog auditLog = new AuditLog(operation, transactionId, oldQuantity, newQuantity, oldPrice, newPrice);
        auditLogRepository.save(auditLog);

        log.info("AUDIT LOG [{}]: Transaction ID={}, quantity {} -> {}, price {} -> {}",
                operation, transactionId, oldQuantity, newQuantity, oldPrice, newPrice);
    }


}
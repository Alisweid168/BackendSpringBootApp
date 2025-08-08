package com.example.sales_system.controller;


import com.example.sales_system.entity.Sale;
import com.example.sales_system.entity.SaleTransaction;
import com.example.sales_system.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin(origins = "*")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @GetMapping
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sale> getSaleById(@PathVariable Long id) {
        return saleService.getSaleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Sale createSale(@RequestBody Map<String, Object> saleData) {
        Long clientId = Long.valueOf(saleData.get("clientId").toString());
        String seller = saleData.get("seller").toString();
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> transactions = (List<Map<String, Object>>) saleData.get("transactions");

        return saleService.createSale(clientId, seller, transactions);
    }

    @PutMapping("/transactions/{transactionId}")
    public ResponseEntity<SaleTransaction> updateTransaction(
            @PathVariable Long transactionId,
            @RequestBody Map<String, Object> updateData) {
        try {
            Integer quantity = Integer.valueOf(updateData.get("quantity").toString());
            Double price = Double.valueOf(updateData.get("price").toString());

            SaleTransaction updatedTransaction = saleService.updateTransaction(transactionId, quantity, price);
            return ResponseEntity.ok(updatedTransaction);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSale(@PathVariable Long id) {
        boolean deleted = saleService.deleteSale(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}

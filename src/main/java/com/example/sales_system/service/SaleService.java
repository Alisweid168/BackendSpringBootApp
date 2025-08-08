package com.example.sales_system.service;

import com.example.sales_system.entity.Client;
import com.example.sales_system.entity.Product;
import com.example.sales_system.entity.Sale;
import com.example.sales_system.entity.SaleTransaction;
import com.example.sales_system.repository.ClientRepository;
import com.example.sales_system.repository.ProductRepository;
import com.example.sales_system.repository.SaleRepository;
import com.example.sales_system.repository.SaleTransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private SaleTransactionRepository transactionRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AuditService auditService;

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Optional<Sale> getSaleById(Long id) {
        return saleRepository.findById(id);
    }

    @Transactional
    public Sale createSale(Long clientId, String seller, List<Map<String, Object>> transactions) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Sale sale = new Sale(client, seller);
        sale = saleRepository.save(sale);

        double total = 0.0;

        for (Map<String, Object> transactionData : transactions) {
            Long productId = Long.valueOf(transactionData.get("productId").toString());
            Integer quantity = Integer.valueOf(transactionData.get("quantity").toString());
            Double price = Double.valueOf(transactionData.get("price").toString());

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            SaleTransaction transaction = new SaleTransaction(sale, product, quantity, price);
            transactionRepository.save(transaction);

            total += quantity * price;
        }

        sale.setTotal(total);
        return saleRepository.save(sale);
    }

    @Transactional
    public SaleTransaction updateTransaction(Long transactionId, Integer newQuantity, Double newPrice) {
        SaleTransaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        Integer oldQuantity = transaction.getQuantity();
        Double oldPrice = transaction.getPrice();

        // Log the update
        auditService.logTransactionUpdate("UPDATE", transactionId, oldQuantity, newQuantity, oldPrice, newPrice);

        transaction.setQuantity(newQuantity);
        transaction.setPrice(newPrice);

        SaleTransaction updatedTransaction = transactionRepository.save(transaction);

        // Recalculate sale total
        Sale sale = transaction.getSale();
        double newTotal = sale.getTransactions().stream()
                .mapToDouble(t -> t.getQuantity() * t.getPrice())
                .sum();
        sale.setTotal(newTotal);
        saleRepository.save(sale);

        return updatedTransaction;
    }

    public boolean deleteSale(Long id) {
        if (saleRepository.existsById(id)) {
            saleRepository.deleteById(id);
            return true;
        }
        return false;
    }


    public boolean deleteTransaction(Long transactionId) {
        if (transactionRepository.existsById(transactionId)) {
            transactionRepository.deleteById(transactionId);
            return true;
        }
        return false;
    }


}
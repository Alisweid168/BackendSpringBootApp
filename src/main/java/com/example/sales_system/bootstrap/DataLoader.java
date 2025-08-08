package com.example.sales_system.bootstrap;

import com.example.sales_system.entity.Client;
import com.example.sales_system.entity.Product;
import com.example.sales_system.entity.Sale;
import com.example.sales_system.entity.SaleTransaction;
import com.example.sales_system.repository.ClientRepository;
import com.example.sales_system.repository.ProductRepository;
import com.example.sales_system.repository.SaleRepository;
import com.example.sales_system.repository.SaleTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Component
public class DataLoader implements CommandLineRunner {

    @Autowired private ProductRepository productRepository;
    @Autowired private ClientRepository clientRepository;
    @Autowired private SaleRepository saleRepository;
    @Autowired private SaleTransactionRepository saleTransactionRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (productRepository.count() == 0) {
            loadData();
        }
    }

    private void loadData() {
        System.out.println("Loading sample data...");

        List<Product> products = productRepository.saveAll(List.of(
                new Product("MacBook Pro", "Apple laptop", "Electronics", 2499.99),
                new Product("iPhone 15", "Apple smartphone", "Electronics", 1199.99),
                new Product("Standing Desk", "Adjustable desk", "Furniture", 499.99),
                new Product("Clean Code", "Programming book", "Books", 35.99),
                new Product("Pen Set", "Luxury pens", "Stationery", 19.99)
        ));

        List<Client> clients = clientRepository.saveAll(List.of(
                new Client("John", "Doe", "+1-555-0001"),
                new Client("Jane", "Smith", "+1-555-0002"),
                new Client("Bob", "Johnson", "+1-555-0003"),
                new Client("Alice", "Williams", "+1-555-0004"),
                new Client("Charlie", "Brown", "+1-555-0005")
        ));

        // Create 5 sales, each with 1–2 transactions
        for (int i = 0; i < 5; i++) {
            Sale sale = new Sale(clients.get(i), "Seller " + (i + 1));
            sale.setCreationDate(LocalDateTime.now().minusDays(5 - i));
            sale.setTotal(0.0);
            sale = saleRepository.save(sale);

            List<SaleTransaction> transactions = new ArrayList<>();
            transactions.add(new SaleTransaction(sale, products.get(i), 1, products.get(i).getPrice()));

            // Optional second product for more variety
            if (i % 2 == 0) {
                transactions.add(new SaleTransaction(sale, products.get((i + 1) % products.size()), 2, products.get((i + 1) % products.size()).getPrice()));
            }

            saleTransactionRepository.saveAll(transactions);

            double total = transactions.stream().mapToDouble(t -> t.getQuantity() * t.getPrice()).sum();
            sale.setTotal(total);
            saleRepository.save(sale);
        }

        System.out.println("Sample data loading completed!");
    }
}

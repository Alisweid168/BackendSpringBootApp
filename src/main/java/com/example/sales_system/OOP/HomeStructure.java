package com.example.sales_system.OOP;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class HomeStructure implements Structure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String date;
    private int size;

    public HomeStructure(String name, int size, String date) {
        this.name = name;
        this.size = size;
        this.date = date;
    }
}

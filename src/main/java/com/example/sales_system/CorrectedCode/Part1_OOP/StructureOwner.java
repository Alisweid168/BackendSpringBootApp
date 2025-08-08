package com.example.sales_system.CorrectedCode.Part1_OOP;

public abstract class StructureOwner {
    protected String name;

    public StructureOwner(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
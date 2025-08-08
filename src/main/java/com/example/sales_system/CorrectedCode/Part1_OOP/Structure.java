package com.example.sales_system.CorrectedCode.Part1_OOP;

public abstract class Structure<T extends StructureOwner> {
    private T owner;

    public Structure(T owner) {
        this.owner = owner;
    }

    public T getOwner() {
        return owner;
    }

    public void setOwner(T owner) {
        this.owner = owner;
    }
}
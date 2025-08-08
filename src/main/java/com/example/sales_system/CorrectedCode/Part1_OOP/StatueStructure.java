package com.example.sales_system.CorrectedCode.Part1_OOP;

public class StatueStructure extends Structure<CompanyStructureOwner> implements Movable {
    private boolean moved;

    public StatueStructure(CompanyStructureOwner owner) {
        super(owner);
    }

    public void move() { this.moved = true; }

    public boolean isMoved() { return moved; }
}

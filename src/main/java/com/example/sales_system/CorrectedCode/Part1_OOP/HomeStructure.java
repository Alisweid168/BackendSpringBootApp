package com.example.sales_system.CorrectedCode.Part1_OOP;

public class HomeStructure extends Structure<HumanStructureOwner> implements Occupiable {
    private boolean occupied;

    public HomeStructure(HumanStructureOwner owner) {
        super(owner);
    }

    public void occupy() { this.occupied = true; }

    public boolean isOccupied() { return occupied; }
}

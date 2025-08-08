package com.example.sales_system.CorrectedCode.Part1_OOP;

public class GardenStructure extends Structure<HumanStructureOwner> implements Occupiable {
    private boolean occupied;

    public GardenStructure(HumanStructureOwner owner) {
        super(owner);
    }

    public void occupy() { this.occupied = true; }

    public boolean isOccupied() { return occupied; }
}

package com.example.sales_system.CorrectedCode.Part1_OOP;

public class VillaStructure extends Structure<HumanStructureOwner> implements Occupiable {
    private boolean occupied;

    public VillaStructure(HumanStructureOwner owner) {
        super(owner);
    }

    public void occupy() { this.occupied = true; }

    public boolean isOccupied() { return occupied; }
}

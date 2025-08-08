package com.example.sales_system.CorrectedCode.Part1_OOP;

public class MobileHomeStructure extends Structure<HumanStructureOwner> implements Occupiable, Movable {
    private boolean occupied;
    private boolean moved;

    public MobileHomeStructure(HumanStructureOwner owner) {
        super(owner);
    }

    public void occupy() { this.occupied = true; }

    public boolean isOccupied() { return occupied; }

    public void move() { this.moved = true; }

    public boolean isMoved() { return moved; }
}

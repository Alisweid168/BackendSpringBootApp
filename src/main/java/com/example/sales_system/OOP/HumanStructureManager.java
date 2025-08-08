package com.example.sales_system.OOP;

import lombok.Data;

import java.util.List;

@Data
public class HumanStructureManager {
    private int id;
    private String name;
    private List<StructureOwner> structureOwners;

    public HumanStructureManager( String name, List<StructureOwner> structureOwners) {
        this.name = name;
        this.structureOwners = structureOwners;
    }
}

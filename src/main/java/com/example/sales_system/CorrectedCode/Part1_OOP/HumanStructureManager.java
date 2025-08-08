package com.example.sales_system.CorrectedCode.Part1_OOP;

import java.util.ArrayList;
import java.util.List;

public class HumanStructureManager<T extends Structure<HumanStructureOwner>> {
    private List<T> structures = new ArrayList<>();

    public void addStructure(T structure) {
        structures.add(structure);
    }

    public List<T> getStructures() {
        return structures;
    }
}

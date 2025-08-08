package com.example.sales_system.CorrectedCode.Part1_OOP;

public class Main {
    public static void main(String[] args) {
        HumanStructureOwner ali = new HumanStructureOwner("Ali");
        HomeStructure home = new HomeStructure(ali);
        home.occupy();

        HumanStructureManager<HomeStructure> manager = new HumanStructureManager<>();
        manager.addStructure(home);

        System.out.println("Is home occupied? " + home.isOccupied());
        System.out.println("Owner: " + home.getOwner().getName());
    }
}

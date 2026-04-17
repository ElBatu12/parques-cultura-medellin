package com.example;

public class Main {
    public static void main(String[] args) {

        Asalariado emp1 = new Asalariado("Ana Pérez", "E001", 2500.0, 300.0);
        PorHoras emp2 = new PorHoras("Carlos Ruiz", "E002", 120, 15.0);

        Asalariado empBonoBad = new Asalariado("Luis", "E003", 900, -50);
        PorHoras empHorasBad  = new PorHoras("María", "E004", 200, 12.0);

        System.out.println("=== Resumen de Pagos ===");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(empBonoBad);
        System.out.println(empHorasBad);

        System.out.println("\n=== Caso Extra ===");
        PorHoras empExtra = new PorHoras("Sofía Torres", "E005", 160, 25.0);
        System.out.println(empExtra);

        Asalariado empExtra2 = new Asalariado("Juan García", "E006", 3000.0, 1000.0);
        System.out.println(empExtra2);
    }
}

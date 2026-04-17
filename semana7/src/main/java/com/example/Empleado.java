package com.example;

public class Empleado {
    private String nombre;
    private String id;
    private double salarioBase;

    public Empleado(String nombre, String id, double salarioBase) {
        this.nombre = nombre;
        this.id = id;
        setSalarioBase(salarioBase);
    }

    public String getNombre()      { return nombre; }
    public String getId()          { return id; }
    public double getSalarioBase() { return salarioBase; }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase >= 1000) {
            this.salarioBase = salarioBase;
        } else {
            System.out.println("❌ Salario inválido. Debe ser >= 1000. Se asigna 1000.");
            this.salarioBase = 1000;
        }
    }

    public double calcularPago() {
        return salarioBase;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " — Pago: $" + calcularPago();
    }
}

package com.example;

public class PorHoras extends Empleado {

    private int horasTrabajadas;
    private double tarifaHora;

    public PorHoras(String nombre, String id, int horasTrabajadas, double tarifaHora) {
        super(nombre, id, 0);
        setHorasTrabajadas(horasTrabajadas);
        this.tarifaHora = tarifaHora;
    }

    public double getTarifaHora()   { return tarifaHora; }
    public int getHorasTrabajadas() { return horasTrabajadas; }

    public void setHorasTrabajadas(int horas) {
        if (horas >= 0 && horas <= 160) {
            this.horasTrabajadas = horas;
        } else {
            System.out.println("❌ Horas inválidas (0–160). Se asigna el límite.");
            this.horasTrabajadas = horas > 160 ? 160 : 0;
        }
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * tarifaHora;
    }
}

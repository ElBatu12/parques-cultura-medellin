package com.example;

public class Asalariado extends Empleado {

    private double bonoDesempeno;

    public Asalariado(String nombre, String id, double salarioBase, double bono) {
        super(nombre, id, salarioBase);
        setBonoDesempeno(bono);
    }

    public double getBonoDesempeno() { return bonoDesempeno; }

    public void setBonoDesempeno(double bono) {
        if (bono >= 0) {
            this.bonoDesempeno = bono;
        } else {
            System.out.println("❌ El bono no puede ser negativo. Se asigna 0.");
            this.bonoDesempeno = 0;
        }
    }

    @Override
    public double calcularPago() {
        return getSalarioBase() + bonoDesempeno;
    }
}

package Ejercicio2;

abstract class Empleado {
    protected String nombre;
    protected double salarioBase;

    // Constructor
    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }


    public abstract double calcularSalario();

    public void mostrarDetalles() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario total: $" + calcularSalario());
        System.out.println("-----------------------------");
    }
}

class Gerente extends Empleado {
    private final double bono;

    public Gerente(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}

class Vendedor extends Empleado {
    private final double comision;

    public Vendedor(String nombre, double salarioBase, double comision) {
        super(nombre, salarioBase);
        this.comision = comision;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + comision;
    }
}

public class Main {
    public static void main(String[] args) {

        Empleado gerente = new Gerente("Laura Gómez", 2500, 1000);
        Empleado vendedor = new Vendedor("Carlos Pérez", 1500, 500);

        // Mostrar detalles
        gerente.mostrarDetalles();
        vendedor.mostrarDetalles();
    }
}

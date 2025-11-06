package Ejercicio1;

abstract class Figura {

    public abstract double calcularArea();


    public void mostrarArea() {
        System.out.println("El área de la figura es: " + calcularArea());
    }
}

class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}


class Rectangulo extends Figura {
    private final double base;
    private final double altura;


    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }


    @Override
    public double calcularArea() {
        return base * altura;
    }
}

public class Main {
    public static void main(String[] args) { 
        Figura c = new Circulo(5);
        Figura r = new Rectangulo(4, 6);

        // Mostrar áreas
        System.out.println("Area del círculo:");
        c.mostrarArea();
        System.out.println("Area del rectángulo:");
        r.mostrarArea();
    }
    }
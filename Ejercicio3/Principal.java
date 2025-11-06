package Ejercicio3;

abstract class Animal {
    void comer() {
        System.out.println("El animal está comiendo");
    }
}

public class Principal {
    public static void main(String[] args) {

        Animal a = new Animal(); 
        a.comer();
    }
}

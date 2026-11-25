package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Modulo modulo1 = new Modulo();
        Modulo modulo2 = new Modulo();
        Modulo modulo3 = new Modulo();

        modulo1.nombre = "Modulo 1";
        modulo1.lenguaje = "Java";
        modulo1.version = "1.0";
        modulo1.terminado = false;

        modulo2.nombre = "Modulo 2";
        modulo2.lenguaje = "Python";
        modulo2.version = "3.0";
        modulo2.terminado = false;

        modulo3.nombre = "Modulo 3";
        modulo3.lenguaje = "JavaScript";
        modulo3.version = "2.0";
        modulo3.terminado = false;

        modulo1.mostrarInformacion();
        modulo1.mostrarEstado();
        modulo1.mostrarVersion();

        modulo2.mostrarInformacion();
        modulo2.mostrarEstado();
        modulo2.mostrarVersion();

        modulo3.mostrarInformacion();
        modulo3.mostrarEstado();
        modulo3.mostrarVersion();

        System.out.println();

        modulo1.marcarTerminado();
        modulo1.mostrarEstado();

        modulo2.marcarTerminado();
        modulo2.mostrarEstado();

        modulo3.marcarTerminado();
        modulo3.mostrarEstado();
    }
}

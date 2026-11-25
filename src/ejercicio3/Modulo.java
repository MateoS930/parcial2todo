package ejercicio3;

public class Modulo {
    String nombre;
    String lenguaje;
    String version;
    boolean terminado;

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Lenguaje: " + lenguaje);
        System.out.println("Version: " + version);
        System.out.println("Terminado: " + terminado);
    }

    public void marcarTerminado() {
        terminado = true;
    }

    public void marcarNoTerminado() {
        terminado = false;
    }

    public void mostrarEstado() {
        if (terminado) {
            System.out.println("El modulo " + nombre + " está terminado.");
        } else {
            System.out.println("El modulo " + nombre + " no está terminado.");
        }
    }

    public void mostrarVersion() {
        System.out.println("Version: " + version);
    }
}

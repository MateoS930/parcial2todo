package Ejercicio5.Prueba;
import Ejercicio5.Usuario.Usuario;

public class Main {
    public static void main(String[] args) {

        // Crear un objeto de la clase Usuario
        Usuario usuario1 = new Usuario();

        // Asignar valores a los atributos del objeto utilizando setters
        usuario1.setUsername("Juan");
        usuario1.setCorreo("pepe@hotmail.com");
        usuario1.setNivel(1);
        usuario1.setActivo(false);

        // mostrar los datos del usuario usando getters
        System.out.println("Datos del usuario:");
        System.out.println("Nombre: " + usuario1.getUsername());
        System.out.println("Correo: " + usuario1.getCorreo());
        System.out.println("Nivel: " + usuario1.getNivel());
        System.out.println("Activo: " + usuario1.getActivo());

        // Intentar asignar un nivel negativo
        System.out.println("\n=== Validación de nivel negativo ===");
        usuario1.setNivel(-10);
        System.out.println("Nivel despues de la validación: " + usuario1.getNivel());

        // activar desactivar usuario
        usuario1.activar();
        System.out.println("Usuario activado: " + usuario1.getActivo());

        usuario1.desactivar();
        System.out.println("Usuario desactivado: " + usuario1.getActivo());

    }
}

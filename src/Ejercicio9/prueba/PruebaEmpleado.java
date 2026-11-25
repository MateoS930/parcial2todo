package Ejercicio9.prueba;
import Ejercicio9.empleado.Empleado;

public class PruebaEmpleado {
    public static void main(String[] args) {

        // Crear dos empleados
        Empleado empleado1 = new Empleado("Carlos", "Perez", 1200);
        Empleado empleado2 = new Empleado("Ana", "Gomez", 1500);

        // Mostrar salarios anuales iniciales
        System.out.println("SALARIOS ANUALES INICIALES");

        System.out.println(empleado1.getPrimerNombre() + " "
                + empleado1.getApellidoPaterno()
                + ": $" + empleado1.calcularSalarioAnual());

        System.out.println(empleado2.getPrimerNombre() + " "
                + empleado2.getApellidoPaterno()
                + ": $" + empleado2.calcularSalarioAnual());

        // Aplicar aumento del 10%
        empleado1.aumentarSalario();
        empleado2.aumentarSalario();

        // Mostrar salarios anuales actualizados
        System.out.println("\nSALARIOS ANUALES CON AUMENTO DEL 10%");

        System.out.printf("%s %s: $%.2f%n",
                empleado1.getPrimerNombre(),
                empleado1.getApellidoPaterno(),
                empleado1.calcularSalarioAnual());

        System.out.printf("%s %s: $%.2f%n",
                empleado2.getPrimerNombre(),
                empleado2.getApellidoPaterno(),
                empleado2.calcularSalarioAnual());
    }
}

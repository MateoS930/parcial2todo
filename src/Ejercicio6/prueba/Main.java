package Ejercicio6.prueba;
import Ejercicio6.proyecto.Proyecto;

public class Main {
    public static void main(String[] args) {


        //Crear un aobjeto de la clase Proyecto
        Proyecto proyecto1 = new Proyecto();

        //Asignar valores a los atributos del proyecto usando setters
        proyecto1.setNombre("App Movil");
        proyecto1.setProgreso(40);
        proyecto1.setResponsable("Robert");
        proyecto1.setTerminado(false);

        //Mostrar datos utilizando getters
        System.out.println("DATOS DEL PROYECTO:");
        System.out.println("Nombre: " + proyecto1.getNombre());
        System.out.println("Progreso: " + proyecto1.getProgreso());
        System.out.println("Responsable: " + proyecto1.getResponsable());
        System.out.println("Terminado: " + proyecto1.isTerminado());

        //Probar el metodo avanzar
        System.out.println("AVANCE DEL PROYECTO:");
        proyecto1.avanzar(30);
        System.out.println("Progreso actualizado: " + proyecto1.getProgreso() + "%");

        //Intentar superar el limite de progreso
        System.out.println("INTENTANDO SUPERAR EL LIMITE DE PROGRESO:");
        proyecto1.avanzar(100);

        System.out.println("Progreso actualizado: " + proyecto1.getProgreso() + "%");

        // Probar un progreso negativo
        System.out.println("PROGRESO NEGATIVO");

        proyecto1.setProgreso(50);
        proyecto1.setProgreso(20);

        System.out.println("Progreso despues de la validacion: " + proyecto1.getProgreso() + "%");


        // Probar un progreso mayor que 100
        System.out.println("PROGRESO MAYOR QUE 100");

        proyecto1.setProgreso(50);
        proyecto1.setProgreso(60);

        System.out.println("Progreso despues de la validacion: " + proyecto1.getProgreso() + "%");


        // 8. Probar un avance negativo
        System.out.println("AVANCE NEGATIVO");

        proyecto1.setProgreso(60);
        proyecto1.avanzar(-30);

        System.out.println("Progreso despues de avanzar: "
                + proyecto1.getProgreso() + "%");


    }
}

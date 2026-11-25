package Ejercicio6.proyecto;

public class Proyecto {
    private String nombre;
    private int progreso;
    private String responsable;
    private boolean terminado;

    //Getters

    public String getNombre() {
        return nombre;
    }

    public int getProgreso() {
        return progreso;
    }

    public String getResponsable() {
        return responsable;
    }

    public boolean isTerminado() {
        return terminado;
    }

    //Setters

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setProgreso(int progreso) {
        if (progreso >= 0 && progreso <= 100){
            this.progreso = progreso;
        } else {
            throw new IllegalArgumentException("El progreso debe estar entre 0 y 100");
        }
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public void setTerminado(boolean terminado) {
        this.terminado = terminado;
    }

    /* Ya tenemos nuestros cuatro atributos privados, getters y setters
    Ahora crearemos el metodo de comportamiento que solicita el enunciado */

    // metodo para avanzar el progreso de proyecto

    public void avanzar(int porcentaje){
        if (porcentaje > 0){
            if (this.progreso + porcentaje <= 100){
                this.progreso += porcentaje;
            } else {
                this.progreso = 100;
            }
        }
    }
}

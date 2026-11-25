package Ejercicio9.empleado;

public class Empleado {
    // Atributos
    private String primerNombre;
    private String apellidoPaterno;
    private double salarioMensual;

    // Constructor
    public Empleado(String primerNombre, String apellidoPaterno, double salarioMensual) {
        setPrimerNombre(primerNombre);
        setApellidoPaterno(apellidoPaterno);
        setSalarioMensual(salarioMensual);
    }

    // Métodos establecer y obtener
    public void setPrimerNombre(String primerNombre) {
        if (primerNombre != null && !primerNombre.trim().isEmpty()) {
            this.primerNombre = primerNombre;
        }
    }

    public String getPrimerNombre() {
        return primerNombre;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        if (apellidoPaterno != null && !apellidoPaterno.trim().isEmpty()) {
            this.apellidoPaterno = apellidoPaterno;
        }
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (Double.isFinite(salarioMensual) && salarioMensual > 0) {
            this.salarioMensual = salarioMensual;
        }
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    // Calcular salario anual
    public double calcularSalarioAnual() {
        return salarioMensual * 12;
    }

    // Aplicar aumento del 10%
    public void aumentarSalario() {
        setSalarioMensual(salarioMensual * 1.10);
    }
}

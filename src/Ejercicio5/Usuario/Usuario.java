package Ejercicio5.Usuario;

public class Usuario {
    private String Nombre;
    private String Correo;
    private int nivel;
    private boolean activo;

    // Getter y Setter de username
    public String getUsername() {
        return Nombre;
    }

    public void setUsername(String username) {
        if (username != null && !username.trim().isEmpty()){
            this.Nombre = username;
        }
    }

    //Getter y Setter de correo
    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo){
        if (correo != null && !correo.trim().isEmpty()){
            this.Correo = correo;
        }
    }

    //Getter y Setter de nivel
    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel){
        if (nivel >= 0){
            this.nivel = nivel;
        }
    }

    //Getter y Setter de activo
    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo){
        this.activo = activo;
    }


    // Metodos para activar y desactivar el usuario

    public void activar() {
        this.activo = true;
    }
    public void desactivar() {
        this.activo = false;
    }

}
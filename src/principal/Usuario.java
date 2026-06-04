package principal;

import java.util.Scanner;

public class Usuario {

    static Scanner seleccion = new Scanner(System.in);

    public static void main(String[] args) {
    }

    private String nombre;
    private String email;
    private String contraseña;
    private String paisDeNacimiento;

    public Usuario(String nombre, String email, String contraseña, String paisDeNacimiento) {
        this.nombre = nombre;
        this.email = email;
        this.contraseña = contraseña;
        this.paisDeNacimiento = paisDeNacimiento;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getContraseña(){
        return contraseña;
    }
    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }
    public String getPaisDeNacimiento(){
        return paisDeNacimiento;
    }
    public void setPaisDeNacimiento(String paisDeNacimiento){
        this.paisDeNacimiento = paisDeNacimiento;
    }
}






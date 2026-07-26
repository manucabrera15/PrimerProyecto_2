package principal;

import java.util.Scanner;

public abstract class Usuario {

    private String nombre;
    private String apellido;
    private String email;
    private String contraseña;
    private String paisDeNacimiento;

    public Usuario(String nombre, String apellido, String email, String contraseña, String paisDeNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.contraseña = contraseña;
        this.paisDeNacimiento = paisDeNacimiento;
    }
    public abstract String getTipoUsuario();

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getApellido(){
        return apellido;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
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






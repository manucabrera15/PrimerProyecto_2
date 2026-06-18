package principal;

public class Tester extends Usuario{

    private String rol;

    public Tester(String nombre, String email, String contraseña, String paisDeNacimiento, String rol) {
        super(nombre, email, contraseña, paisDeNacimiento);
        this.rol = rol;
    }

    @Override
    public String getTipoUsuario() {
        return "Tester";
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
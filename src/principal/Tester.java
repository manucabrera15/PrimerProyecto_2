package principal;

public class Tester extends Usuario{

    private String nivel;

    public Tester(String nombre, String apellido, String email, String contraseña, String paisDeNacimiento, String nivel) {
        super(nombre, apellido, email, contraseña, paisDeNacimiento);
        this.nivel = nivel;
    }

    @Override
    public String getTipoUsuario() {
        return "Tester";
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
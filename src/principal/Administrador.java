package principal;

public class Administrador extends Usuario{

    private String tipo;


    public Administrador(String nombre, String email, String contraseña, String paisDeNacimiento, String tipo) {
        super(nombre, email, contraseña, paisDeNacimiento);
        this.tipo=tipo;
    }

    @Override
    public String getTipoUsuario() {
        return "Administrador";
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}


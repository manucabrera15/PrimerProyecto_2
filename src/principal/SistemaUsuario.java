package principal;
import java.util.ArrayList;
import java.util.List;
public class SistemaUsuario {

    private List<Usuario> usuarios;

    public SistemaUsuario() {

        usuarios = new ArrayList<>();


        usuarios.add(new Administrador
                (
                        "Juan",
                        "admin@gmail.com",
                        "1234",
                        "Uruguay",
                        "Administrador general")
        );

        usuarios.add(
                new Tester(
                        "Ana",
                        "tester@gmail.com",
                        "5678",
                        "Argentina",
                        "Tester junior"
                )
        );
    }

    public boolean login(String email, String contraseña) {

        for (Usuario usuario : usuarios) {

            if (usuario.getEmail().equals(email)
                    && usuario.getContraseña().equals(contraseña)) {

                return true;
            }
        }

        return false;
    }

    public boolean registrarUsuario(Usuario usuario) {

        for (Usuario u : usuarios) {

            if (u.getEmail().equals(usuario.getEmail())) {
                return false;
            }
        }

        usuarios.add(usuario);
        return true;
    }

    public Usuario buscarUsuario(String email) {

        for (Usuario usuario : usuarios) {

            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }

        return null;
    }

    public void mostrarUsuarios() {

        System.out.println("Usuarios registrados:");

        for (Usuario usuario : usuarios) {

            System.out.println(
                    usuario.getNombre()
                            + " - "
                            + usuario.getEmail()
                            + " - "
                            + usuario.getTipoUsuario()
            );
        }

        }
    }


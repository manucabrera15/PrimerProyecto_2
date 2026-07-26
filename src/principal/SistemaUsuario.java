package principal;
import java.util.ArrayList;
import java.util.List;

public class SistemaUsuario {

    private static SistemaUsuario instancia;

    private List<Usuario> usuarios;


    private SistemaUsuario() {

        usuarios = new ArrayList<>();

        usuarios.add(new Administrador(
                "Juan",
                "Rodriguez",
                "juan@gmail.com",
                "123456",
                "Uruguay",
                "Administrador general"
        ));

        usuarios.add(new Tester(
                "Ana",
                "Gomez",
                "tester@gmail.com",
                "567890",
                "Argentina",
                 "junior"
        ));
    }


    public static SistemaUsuario getInstancia() {

        if (instancia == null) {

            instancia = new SistemaUsuario();

        }

        return instancia;
    }


    public Usuario login(String email, String contraseña) {

        for (Usuario usuario : usuarios) {

            if (usuario.getEmail().equals(email)
                    && usuario.getContraseña().equals(contraseña)) {

                return usuario;
            }
        }

        return null;
    }

    public boolean registrarUsuario(Usuario usuario) throws EmailDuplicadoException {

        for (Usuario u : usuarios) {

            if (u.getEmail().equals(usuario.getEmail())) {

                throw new EmailDuplicadoException(
                        "Ya existe un usuario con ese email");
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

                String tipo = usuario.getTipoUsuario();


                if (usuario instanceof Tester) {

                    Tester tester = (Tester) usuario;

                    tipo = "Tester " + tester.getNivel();
                }


                System.out.println(
                        usuario.getNombre()
                                + " - "
                                + usuario.getApellido()
                                + " - "
                                + usuario.getEmail()
                                + " - "
                                + tipo
                );
            }
        }
    }


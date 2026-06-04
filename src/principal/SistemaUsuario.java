package principal;

public class SistemaUsuario {

    private Usuario[] usuarios;
    private int cantidad;

    public SistemaUsuario() {

        usuarios = new Usuario[10];
        cantidad = 0;

        usuarios[cantidad++] =
                new Administrador(
                        "Juan",
                        "admin@gmail.com",
                        "1234",
                        "Uruguay",
                        "Administrador general"
                );

        usuarios[cantidad++] =
                new Tester(
                        "Ana",
                        "tester@gmail.com",
                        "5678",
                        "Argentina",
                        "Tester junior"
                );
    }
        public boolean login (String email, String contraseña){

            for (int i = 0; i < cantidad; i++) {

                if (usuarios[i].getEmail().equals(email)
                        && usuarios[i].getContraseña().equals(contraseña)) {

                    return true;
                }
            }

            return false;
        }

        public void registrarUsuario (Usuario Usuario){

            if (cantidad < usuarios.length) {
                usuarios[cantidad++] = Usuario;
            }
        }
    public void mostrarUsuarios() {

        System.out.println("Usuarios registrados:");

        for (int i = 0; i < cantidad; i++) {
            System.out.println(
                    usuarios[i].getNombre() +
                            " - " +
                            usuarios[i].getEmail()
            );
        }
    }
    }



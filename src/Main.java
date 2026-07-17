
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import principal.*;

import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {

        public static void main(String[] args) {

            SistemaUsuario sistema = SistemaUsuario.getInstancia();
            Scanner scanner = new Scanner(System.in);
            Usuario usuarioLogueado = null;

            int opcion;

            do {

                mostrarMenu(usuarioLogueado);

                try {

                    opcion = scanner.nextInt();
                    scanner.nextLine();

                } catch (InputMismatchException e) {

                    System.out.println("Debe ingresar un número válido.");

                    scanner.nextLine();
                    opcion = 0;
                    continue;
                }

                switch (opcion) {

                    case 1:

                        try {

                            registrarUsuario(scanner, sistema);

                        } catch (EmailDuplicadoException e) {

                            System.out.println(e.getMessage());

                        } catch (DatosInvalidosException e) {

                            System.out.println(e.getMessage());

                        }

                        break;


                    case 2:

                        if (usuarioLogueado == null) {

                            usuarioLogueado = login(scanner, sistema);

                        } else {

                            System.out.println("Ya hay una sesión iniciada.");
                        }

                        break;


                    case 3:

                        if (usuarioLogueado != null) {

                            sistema.mostrarUsuarios();

                        } else {

                            System.out.println("Debe iniciar sesión.");
                        }

                        break;


                    case 4:

                        if (usuarioLogueado != null) {

                            buscarUsuario(scanner, sistema);

                        } else {

                            System.out.println("Debe iniciar sesión.");
                        }

                        break;


                    case 5:

                        System.out.println("Saliendo...");
                        break;


                    case 6:

                        usuarioLogueado = null;
                        System.out.println("Sesión cerrada.");

                        break;


                    default:

                        System.out.println("Opción inválida");
                }



            } while (opcion != 5);

            scanner.close();
        }



    public static void mostrarMenu(Usuario usuarioLogueado) {

        System.out.println("\n===== MENÚ =====");

        if (usuarioLogueado == null) {

            System.out.println("1 - Registrar usuario");
            System.out.println("2 - Login");
            System.out.println("5 - Salir");

        } else {

            System.out.println("3 - Listar usuarios");
            System.out.println("4 - Buscar usuario");
            System.out.println("6 - Cerrar sesión");
            System.out.println("5 - Salir");
        }

        System.out.print("Seleccione una opción: ");
    }

    public static void registrarUsuario(
            Scanner scanner,
            SistemaUsuario sistema)
            throws EmailDuplicadoException, DatosInvalidosException {


        System.out.println("Registro de usuario");


        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();


        System.out.print("Email: ");
        String email = scanner.nextLine();


        System.out.print("Contraseña: ");
        String contraseña = scanner.nextLine();


        System.out.print("País de nacimiento: ");
        String paisDeNacimiento = scanner.nextLine();


        String errores = "";

        if (nombre.isBlank()) {
            errores += "El nombre es obligatorio\n";
        }

        if (email.isBlank()) {
            errores += "El email es obligatorio\n";
        }

        if (contraseña.isBlank()) {
            errores += "La contraseña es obligatoria\n";
        }


        if (!errores.isEmpty()) {

            throw new DatosInvalidosException(errores);
        }


        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {

            throw new DatosInvalidosException(
                    "El formato del email no es válido");
        }


        if (contraseña.length() < 6) {

            throw new DatosInvalidosException(
                    "La contraseña debe tener mínimo 6 caracteres");
        }

        if (paisDeNacimiento.isBlank()) {

            throw new DatosInvalidosException(
                    "El país de nacimiento es obligatorio");
        }


        System.out.println("Tipo de usuario:");
        System.out.println("1 - Administrador");
        System.out.println("2 - Tester");
        System.out.print("Seleccione una opción: ");

        Usuario usuario;
        int opcionTipo = scanner.nextInt();
        scanner.nextLine();

        if (opcionTipo == 1) {

            System.out.print("Tipo de administrador: ");
            String tipo = scanner.nextLine();

            usuario = new Administrador(
                    nombre,
                    email,
                    contraseña,
                    paisDeNacimiento,
                    tipo
            );

        } else if (opcionTipo == 2) {

            System.out.print("Rol del tester: ");
            String rol = scanner.nextLine();

            usuario = new Tester(
                    nombre,
                    email,
                    contraseña,
                    paisDeNacimiento,
                    rol
            );

        } else {

            throw new DatosInvalidosException(
                    "Tipo de usuario inexistente");
        }


        sistema.registrarUsuario(usuario);

        System.out.println("Usuario registrado correctamente");


    }
        public static Usuario login(
            Scanner scanner,
            SistemaUsuario sistema) {

            System.out.println("Inicio de sesión");

            System.out.print("Ingrese email: ");
        String emailIngresado = scanner.nextLine();

            System.out.print("Ingrese contraseña: ");
            String contraseñaIngresada = scanner.nextLine();

            Usuario usuario =
                sistema.login(emailIngresado, contraseñaIngresada);

            if (usuario != null) {

            System.out.println("Login exitoso");

        } else {

            System.out.println("Credenciales incorrectas");
        }

        return usuario;
    }


        public static void buscarUsuario(
                Scanner scanner,
                SistemaUsuario sistema) {

            System.out.println("Buscar usuario");

            System.out.print("Ingrese email: ");
            String email = scanner.nextLine();

            Usuario usuario = sistema.buscarUsuario(email);

            if (usuario != null) {
                System.out.println("Usuario encontrado");
                System.out.println("Nombre: " + usuario.getNombre());
                System.out.println("Email: " + usuario.getEmail());
                System.out.println("País: " + usuario.getPaisDeNacimiento());
                System.out.println("Tipo: " + usuario.getTipoUsuario());

            } else {

                System.out.println("Usuario no encontrado");
            }
        }
}




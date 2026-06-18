
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import principal.Administrador;
import principal.SistemaUsuario;
import principal.Tester;
import principal.Usuario;

import java.util.Scanner;


public class Main {

        public static void main(String[] args) {

            SistemaUsuario sistema = new SistemaUsuario();
            Scanner scanner = new Scanner(System.in);

            int opcion;

            do {

                mostrarMenu();

                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1:
                        registrarUsuario(scanner, sistema);
                        break;

                    case 2:
                        login(scanner, sistema);
                        break;

                    case 3:
                        sistema.mostrarUsuarios();
                        break;

                    case 4:
                        buscarUsuario(scanner, sistema);
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción inválida");
                }

            } while (opcion != 5);

            scanner.close();
        }

        public static void mostrarMenu() {

            System.out.println("\n===== MENÚ =====");
            System.out.println("1 - Registrar usuario");
            System.out.println("2 - Login");
            System.out.println("3 - Listar usuarios");
            System.out.println("4 - Buscar usuario");
            System.out.println("5 - Salir");
            System.out.print("Seleccione una opción: ");
        }

        public static void registrarUsuario(
                Scanner scanner,
                SistemaUsuario sistema) {

            System.out.println("Registro");

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            System.out.print("Contraseña: ");
            String contraseña = scanner.nextLine();

            System.out.print("País de nacimiento: ");
            String paisDeNacimiento = scanner.nextLine();
            System.out.println("Tipo de usuario:");
            System.out.println("1 - Administrador");
            System.out.println("2 - Tester");
            System.out.print("Seleccione una opción: ");

            int opcionTipo = scanner.nextInt();
            scanner.nextLine();

            Usuario usuario;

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

            } else {

                System.out.print("Rol del tester: ");
                String rol = scanner.nextLine();

                usuario = new Tester(
                        nombre,
                        email,
                        contraseña,
                        paisDeNacimiento,
                        rol
                );
            }


            if (sistema.registrarUsuario(usuario)) {
                System.out.println("Usuario registrado correctamente");
            } else {
                System.out.println("Ya existe un usuario con ese email");
            }

            sistema.mostrarUsuarios();
        }

        public static void login(
                Scanner scanner,
                SistemaUsuario sistema) {

            System.out.println("Inicio de sesión");

            System.out.print("Ingrese email: ");
            String emailIngresado = scanner.nextLine();

            System.out.print("Ingrese contraseña: ");
            String contraseñaIngresada = scanner.nextLine();

            if (sistema.login(emailIngresado, contraseñaIngresada)) {
                System.out.println("Login exitoso");
            } else {
                System.out.println("Credenciales incorrectas");
            }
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





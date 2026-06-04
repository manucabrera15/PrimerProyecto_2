
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import principal.SistemaUsuario;
import principal.Usuario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Menú");
        System.out.println("1-Registro");
        System.out.println("2-Login");

        SistemaUsuario sistema = new SistemaUsuario();

        Scanner seleccion = new Scanner(System.in);

        String nombre;
        String email;
        String contraseña;
        String paisDeNacimiento;

        int opcion = seleccion.nextInt();
        seleccion.nextLine();

        //Registro

        if (opcion == 1) {
            System.out.println("Registro");

            System.out.print("nombre ");
            nombre = seleccion.nextLine();

            System.out.print("email ");
            email = seleccion.nextLine();

            System.out.print("contraseña ");
            contraseña = seleccion.nextLine();

            System.out.print("paisDeNacimiento ");
            paisDeNacimiento = seleccion.nextLine();

            Usuario usuario = new Usuario(
                    nombre,
                    email,
                    contraseña,
                    paisDeNacimiento
            );
            sistema.registrarUsuario(usuario);

            System.out.println("Usuario registrado correctamente");

            sistema.mostrarUsuarios();

            System.out.println("Inicio de sesion");

            System.out.print("Ingrese email: ");
            String emailIngresado = seleccion.nextLine();

            System.out.print("Ingrese contraseña: ");
            String contraseñaIngresada = seleccion.nextLine();

            if (emailIngresado.equals(email)
                    && contraseñaIngresada.equals(contraseña)) {

                System.out.println("Login exitoso");

            } else {

                System.out.println("Credenciales incorrectas");
            }

        }

        //Login
        else if (opcion == 2) {
            System.out.println("Inicio de sesion");

            System.out.print("Ingrese email: ");
            String emailIngresado = seleccion.nextLine();

            System.out.print("Ingrese contraseña: ");
            String contraseñaIngresada = seleccion.nextLine();

            if (sistema.login(emailIngresado, contraseñaIngresada)) {

                System.out.println("Login exitoso");
            } else System.out.println("Credenciales incorrectas");
        } else System.out.println("Opcion invalida");

    }
}







package principal;

import java.util.Scanner;

public class Usuario {

    static Scanner seleccion = new Scanner(System.in);

    public static void main(String[] args) {
        String nombre = "";
        String email = "";
        String contraseña = "";
        String paisDeNacimiento = "";

        System.out.println("Menú");
        System.out.println("1-Registro");
        System.out.println("2-Login");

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

            System.out.println("Usuario registrado correctamente");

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

            if (emailIngresado.equals(email)
                    && contraseñaIngresada.equals(contraseña)){

                System.out.println("Login exitoso");
            } else System.out.println("Credenciales incorrectas");
        }

         else System.out.println("Opcion invalida");

        }
            }




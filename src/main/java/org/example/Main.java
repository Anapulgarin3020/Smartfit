package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Membresia SMARTFIT🏋️‍♀️");
        System.out.println("--------------------");
        //Objetivo: Crear un software que permita el ingreso de usuario con nombre y contraseña
        //Que solo permita hasta 2 intentos
        //Y si no ingresa correctamente lo bloquee

        //1. Simulando los datos de BD

        String nombreGuardadoEnBaseDeDatos="Anap2004";
        String contraseñaGuardabaBD="Ana1239";

        //2.Capturando los datos de usuario:


        //3. Comparar si los datos coinciden o no

        //4. Contador de opciones (Intentos)
        Integer contador=0;
        while (contador<3){
            Scanner leerTeclado= new Scanner(System.in);
            System.out.println("1. Digita tu usuario.");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2. Digita tu contraseña.");
            String contraseñaDigitada=leerTeclado.nextLine();

            if (nombreGuardadoEnBaseDeDatos.equals(nombreDigitado)&& contraseñaGuardabaBD.equals(contraseñaDigitada)){
                System.out.println("Bienvenid@");
                break;

            }else {
                System.out.println("No se permite el ingreso.");
                contador++;

            }
        }

    }
}
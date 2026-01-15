import java.util.Scanner;

public class practica1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // este es un objeto de "clase Scanner" que utiliza la consola para
                                             // ingresar la info

        // practica 1: mostrar por consola un mensaje mediante el SYSO

        System.out.println("Hola mundo");

        // practica 2: pedir por consola el nombre y edad de una persona y mostrarlo

        System.out.println("Introduce tu nombre:");
        String nombre = sc.nextLine();
        System.out.println("Introduce tu edad:");
        int edad = sc.nextInt();

        System.out.println("Tu nombre es " + nombre + " y tu edad es " + edad + ".");

        // 

        sc.close();

    }

}
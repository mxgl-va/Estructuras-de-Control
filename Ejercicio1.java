package estructurasdecontrol;

import java.util.Scanner;

/**
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nombre, carrera;
        double estatura;
        int edad;
        System.out.println("Ingrese su nombre:");
        nombre = teclado.nextLine();
        
        System.out.println("Ingrese su edad:");
        edad = teclado.nextInt();
        System.out.println("Ingrese su carrera:");
        carrera = teclado.next();
        
        System.out.println("Ingrese su estatura:");
        estatura = teclado.nextDouble();
        
        System.out.println("Nombre:"+ nombre);
        System.out.println("Edad:"+ edad);
        System.out.println("Carrera:"+ carrera);
        System.out.println("Estatura:"+ estatura);
        teclado.close();
    }
}


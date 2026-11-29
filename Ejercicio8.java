package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio8{ 
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in); 
    String contraseña;
        System.out.println("Ingrese la contraseña:");
        contraseña = teclado.nextLine();
        while (!contraseña.equals("java2026")) {
            System.out.println("Contraseña incorrecta.");
            System.out.println("Ingrese nuevamente la contraseña:");
            contraseña = teclado.nextLine();
        }
        System.out.println("Acceso concedido.");
        teclado.close();
    }
}

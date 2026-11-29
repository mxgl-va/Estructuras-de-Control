package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio9 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in); 
        int numero, i;
        System.out.println("Ingrese un número entero:");
        numero = teclado.nextInt();
        for (i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
        teclado.close();
    }
}

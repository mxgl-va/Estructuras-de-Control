package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio11 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);     
    int numero, mayor, menor, i;
        System.out.println("Ingrese el número 1:");
        numero = teclado.nextInt();
        mayor = numero;
        menor = numero;
        for (i = 2; i <= 10; i++) {
            System.out.println("Ingrese el número " + i + ":");
            numero = teclado.nextInt();
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
        teclado.close();
    }
}

package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio10 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);     
        int numero, suma, i;
        double promedio;
        suma = 0;
        for (i = 1; i <= 10; i++) {
            System.out.println("Ingrese el número " + i + ":");
            numero = teclado.nextInt();
            suma = suma + numero;
        }
        promedio = (double) suma / 10;
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        teclado.close();
    }
}
package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio7 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
        int numero,cantidad,suma;
        cantidad = 0;
        suma = 0;
        System.out.println("Ingrese números positivos");
        System.out.println("Para terminar, ingrese un número negativo");
        numero = teclado.nextInt();
        while (numero >= 0) {
            cantidad++;
            suma += numero;
            System.out.print("Ingrese otro número:");
            numero = teclado.nextInt();
        }
        System.out.println("Cantidad de números ingresados:" + cantidad);
        System.out.println("Suma total: " + suma);
        teclado.close();
    }
}

package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio5 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
        double nota;
        System.out.println("Ingrese una calificación entre 0 y 10:");
        nota = teclado.nextDouble();
            while (nota < 0 || nota > 10) {
                System.out.println("Error. La nota debe estar entre 0 y 10");
                System.out.println("Ingrese nuevamente la calificación:");
                nota = teclado.nextDouble();
            }
                if (nota >= 9) {
                    System.out.println("Excelente (9 - 10)");
                } else if (nota >= 8) {
                    System.out.println("Muy Bueno (8 - 8.99)");
                } else if (nota >= 7) {
                    System.out.println("Bueno (7 - 7.99)");
                } else if (nota >= 5) {
                    System.out.println("Regular (5 - 6.99)");
                } else {
                    System.out.println("Deficiente (0 - 4.99)");
                }
                teclado.close();
            }
    }
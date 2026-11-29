package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese su edad:");
        int edad = teclado.nextInt();
        if(edad>=18){
            System.out.println("Es mayor de edad");
        }
        teclado.close();
    }
}

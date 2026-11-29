
package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int num1,num2,suma,resta,multiplicacion,division,residuo;
        System.out.println("Ingrese el primer número:");
        num1 = teclado.nextInt();
        System.out.println("Ingrese el segundo número:");
        num2 = teclado.nextInt();
        suma = num1+num2;
        resta = num1-num2;
        multiplicacion = num1*num2;
        division = num1/num2;
        residuo = num1%num2;
        System.out.println("Suma:"+suma);
        System.out.println("Resta:"+resta);
        System.out.println("Multiplicación:"+multiplicacion);
        System.out.println("División:"+division);
        System.out.println("Residuo:"+residuo);
        teclado.close();
}
}
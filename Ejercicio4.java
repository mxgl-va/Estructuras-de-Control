package estructurasdecontrol;
import java.util.Scanner;
/**
 *
 * @author Miguel Ángel Vaca Murillo
 */
public class Ejercicio4 {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese la nota del estudiante:");
        double nota = teclado.nextDouble();
        if(nota>=7){
            System.out.println("Aprobado");
        }else{
            System.out.println("Reprobado");
        }
        teclado.close();
    }
}
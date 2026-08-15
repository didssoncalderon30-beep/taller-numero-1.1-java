import java.util.Scanner;
public class Ejercicio15 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double lecturaAnterior, lecturaActual, costoKilovatio;
double consumo, total;
System.out.print("Ingrese la lectura anterior: ");
 lecturaAnterior = sc.nextDouble();
System.out.print("Ingrese la lectura actual: ");
lecturaActual = sc.nextDouble();
System.out.print("Ingrese el costo por kilovatio: ");
costoKilovatio = sc.nextDouble();
 consumo = lecturaActual - lecturaAnterior;
total = consumo * costoKilovatio;
System.out.println("Consumo: " + consumo + " kW");
System.out.println("Total a pagar: " + total);
    }
}

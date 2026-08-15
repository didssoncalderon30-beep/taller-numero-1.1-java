import java.util.Scanner;
public class Ejercicio20 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double capital, intereses, tiempo, razon;
System.out.print("Ingrese el capital del préstamo: ");
        capital = sc.nextDouble();
System.out.print("Ingrese los intereses pagados: ");
    intereses = sc.nextDouble();
tiempo = 4;
     razon = (intereses * 100) / (capital * tiempo);
System.out.println("Porcentaje anual cobrado: " + razon + "%");
    }
}

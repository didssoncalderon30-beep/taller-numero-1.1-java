import java.util.Scanner;
public class Ejercicio19 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double presupuesto;
double ginecologia, traumatologia, pediatria;
System.out.print("Ingrese el presupuesto anual: ");
presupuesto = sc.nextDouble();
ginecologia = presupuesto * 0.40;
traumatologia = presupuesto * 0.30;
pediatria = presupuesto * 0.30;
 System.out.println("Ginecología: " + ginecologia);
System.out.println("Traumatología: " + traumatologia);
System.out.println("Pediatría: " + pediatria);
    }
}

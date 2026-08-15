import java.util.Scanner;

public class Ejercicio4 {
 public static void main(String[] args) {

 Scanner sc = new Scanner(System.in);

 double compra, descuento, totalPagar;
System.out.print("Ingrese el valor de la compra: ");
 compra = sc.nextDouble();
 descuento = compra * 0.15;
        totalPagar = compra - descuento;
        System.out.println("Descuento: " + descuento);
        System.out.println("Total a pagar: " + totalPagar);
        sc.close();
    }
}
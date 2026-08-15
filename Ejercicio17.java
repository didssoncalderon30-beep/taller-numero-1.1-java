import java.util.Scanner;
public class Ejercicio17 {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 double precioFinal, pvp, descuento;
 System.out.print("Ingrese el precio final pagado: ");
precioFinal = sc.nextDouble();
System.out.print("Ingrese el precio de venta al público: ");
 pvp = sc.nextDouble();
descuento = ((pvp - precioFinal) / pvp) * 100;
System.out.println("Porcentaje de descuento: " + descuento + "%");
    }
}
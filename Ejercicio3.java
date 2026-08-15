import java.util.Scanner;
public class Ejercicio3 {
 public static void main (String [] args ){
    Scanner sc = new Scanner(System.in);
    double sueldoBase, venta1, venta2, venta3;
    double totalVentas, comision, sueldoTotal;
    System.out.print("ingrese el sueldo base: ");
    sueldoBase= sc.nextDouble();
    System.out.print("ingrese el valor de la primera venta ");
                venta1 = sc.nextDouble();
    System.out.print("ingrese el valor de la segunda venta ");
                venta2 = sc.nextDouble();
    System.out.print("ingrese el valor de la tercera venta ");
                venta3 = sc.nextDouble(); 
totalVentas = venta1 + venta2 + venta3;
      comision=totalVentas*0.10;
      sueldoTotal = sueldoBase + comision;
    System.out.println(" total de ventas " + totalVentas);
    System.out.println("comision " + comision );
    System.out.println("sueldo total " + sueldoTotal);
    

}
}

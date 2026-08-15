import java.util.Scanner;
public class Ejercicio9 {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 double horas, precioHora;
 double sueldoBase, impuesto, sueldoNeto;
 System.out.print("Ingrese las horas trabajadas: ");
horas = sc.nextDouble();
 System.out.print("Ingrese el precio de la hora: ");
precioHora = sc.nextDouble();
sueldoBase = horas * precioHora;
impuesto = sueldoBase * 0.20;
sueldoNeto = sueldoBase - impuesto;
System.out.println("Sueldo base: " + sueldoBase);
 System.out.println("Descuento por impuestos: " + impuesto);
System.out.println("Sueldo neto: " + sueldoNeto);
    }
}
    


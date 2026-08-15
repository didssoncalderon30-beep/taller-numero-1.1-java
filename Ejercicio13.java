import java.util.Scanner;
public class Ejercicio13 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n1, n2, n3, n4, n5, n6, n7, n8;
double total;
 System.out.print("Ingrese cantidad de billetes de 50000: ");
n1 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 20000: ");
n2 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 10000: ");
n3 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 5000: ");
 n4 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 2000: ");
n5 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 1000: ");
n6 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 500: ");
     n7 = sc.nextInt();
System.out.print("Ingrese cantidad de billetes de 100: ");
n8 = sc.nextInt();
total = (n1 * 50000)
 + (n2 * 20000)
 + (n3 * 10000)
 + (n4 * 5000)
 + (n5 * 2000)
 + (n6 * 1000)
 + (n7 * 500)
 + (n8 * 100);
System.out.println("El dinero total en el banco es: " + total);
    }
}

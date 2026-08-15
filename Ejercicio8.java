import java.util.Scanner;

public class Ejercicio8 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
 double a, b, c, p, area;
 System.out.print("Ingrese el lado A: ");
 a = sc.nextDouble();
 System.out.print("Ingrese el lado B: ");
 b = sc.nextDouble();
 System.out.print("Ingrese el lado C: ");
        c = sc.nextDouble();
        p = (a + b + c) / 2;
 area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
System.out.println("El semiperímetro es: " + p);
 System.out.println("El área del triángulo es: " + area);
    }
}


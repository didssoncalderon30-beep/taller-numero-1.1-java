import java.util.Scanner;
public class Ejercicio14 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 double a, b, c, d, e, f;
double x, y;
 System.out.print("Ingrese a: ");
a = sc.nextDouble();
System.out.print("Ingrese b: ");
b = sc.nextDouble();
System.out.print("Ingrese c: ");
c = sc.nextDouble();
System.out.print("Ingrese d: ");
d = sc.nextDouble();
System.out.print("Ingrese e: ");
e = sc.nextDouble();
System.out.print("Ingrese f: ");
f = sc.nextDouble();
x = (c * e - b * f) / (a * e - b * d);
y = (a * f - c * d) / (a * e - b * d);
System.out.println("Valor de X: " + x);
System.out.println("Valor de Y: " + y);
    }
}

import java.util.Scanner;
public class Ejercicio10 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double chelines, pesetasChelines;
 double dracmas, pesetasDracmas, francos;
double pesetas, dolares, liras;

System.out.print("Ingrese cantidad de chelines austriacos: ");
        chelines = sc.nextDouble();
        pesetasChelines = (chelines * 956.871) / 100;
System.out.println("Pesetas equivalentes: " + pesetasChelines);
System.out.print("Ingrese cantidad de dracmas griegos: ");
        dracmas = sc.nextDouble();
        pesetasDracmas = (dracmas * 88.607) / 100;
        francos = pesetasDracmas / 20.110;
 System.out.println("Francos franceses equivalentes: " + francos);
System.out.print("Ingrese cantidad de pesetas: ");
        pesetas = sc.nextDouble();
        dolares = pesetas / 122.499;
        liras = (pesetas * 100) / 9.289;
System.out.println("Dólares equivalentes: " + dolares);
 System.out.println("Liras equivalentes: " + liras);
    }
}

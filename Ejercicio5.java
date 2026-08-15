import java.util.Scanner;

public class Ejercicio5 {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
  double parcial1, parcial2, parcial3;
  double examen, trabajo;
  double promedioParciales, notaFinal;

  System.out.print("Ingrese la primera nota parcial: ");
      parcial1 = sc.nextDouble();

  System.out.print("Ingrese la segunda nota parcial: ");
     parcial2 = sc.nextDouble();
  System.out.print("Ingrese la tercera nota parcial: ");
     parcial3 = sc.nextDouble();

  System.out.print("Ingrese la nota del examen final: ");
     examen = sc.nextDouble();

  System.out.print("Ingrese la nota del trabajo final: ");
     trabajo = sc.nextDouble();

     promedioParciales = (parcial1 + parcial2 + parcial3) / 3;

     notaFinal = (promedioParciales * 0.55)
     + (examen * 0.30)
     + (trabajo * 0.15);

  System.out.println("Promedio de parciales: " + promedioParciales);
  System.out.println("Nota final: " + notaFinal);
    }
}
    

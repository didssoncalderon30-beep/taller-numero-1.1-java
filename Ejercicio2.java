import java.util.Scanner;
public class Ejercicio2 {
 public static void main(String[] args ){
    Scanner sc= new Scanner(System.in);
    double capital , interes , dineroFinal ;
  System.out.print("ingrese el capital invertido:" );
  capital= sc.nextDouble();
    interes = capital* 0.02;
    dineroFinal=capital + interes;
    System.out.println("dinero ganado:" + interes);
    System.out.println("dinero despues de un mes: " + dineroFinal);
}
}
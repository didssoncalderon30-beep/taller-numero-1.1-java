import java.util.Scanner;
public class Ejercicio7 {
  public static void main (String [] args ){
    Scanner sc = new Scanner(System.in);
    double metros, pulgadas, pies;
    System.out.print(" ingrese la cantidad de metros");
    metros=sc.nextDouble();
    pulgadas = metros *39.27;
    pies= pulgadas / 12;
    System.out.println("pulgadas:   " + pulgadas );
    System.out.println(" pies:  " + pies  );
}
}
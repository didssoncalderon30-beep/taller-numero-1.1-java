import java.util.Scanner; 
public class Ejercicio1 {
    public static void main (String[] args ){
    Scanner sc= new Scanner(System.in); 
    double edad1,edad2,edad3,
    promedio;
    System.out.print("ingrese la edad de la primera persona: ");
    edad1= sc.nextDouble();
System.out.print("ingrese la edad de la segunda persona: ");
    edad2= sc.nextDouble();
System.out.print("ingrese la edad de la tercera persona: ");
    edad3= sc.nextDouble();
    promedio=(edad1 + edad2+edad3)/3;
    System.out.print("el promedio de edad es: "+ promedio );
}
}
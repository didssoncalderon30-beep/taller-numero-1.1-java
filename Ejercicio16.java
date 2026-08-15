import java.util.Scanner;
public class Ejercicio16 {
public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
double largo = 4;
double ancho = 1.5;
double pieza = 0.5;
double areaLamina;
 double piezas;
double desperdicio;
areaLamina = largo * ancho;
piezas = Math.floor(areaLamina / pieza);
 desperdicio = areaLamina - (piezas * pieza);
System.out.println("Área de la lámina: " + areaLamina + " m2");
System.out.println("Cantidad de piezas: " + piezas);
System.out.println("Desperdicio: " + desperdicio + " m2");
    }
}

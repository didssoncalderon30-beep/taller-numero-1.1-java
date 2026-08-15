import java.util.Scanner;
public class Ejercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double P, T;
        double totalCuotas;
        double recargo;
        double porcentajeRecargo;
        System.out.print("Ingrese el precio al contado: ");
        P = sc.nextDouble();
        System.out.print("Ingrese el valor de cada cuota: ");
        T = sc.nextDouble();
        totalCuotas = T * 12;
        recargo = totalCuotas - P;
        porcentajeRecargo = (recargo / P) * 100;
        System.out.println("Precio al contado: Bs. " + P);
        System.out.println("Total en cuotas: Bs. " + totalCuotas);
        System.out.println("Recargo: Bs. " + recargo);
        System.out.println("Porcentaje de recargo: "
                           + porcentajeRecargo + "%");
    }
}
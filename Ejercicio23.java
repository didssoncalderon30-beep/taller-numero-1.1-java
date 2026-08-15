import java.util.Scanner;

public class Ejercicio23 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double M, N, B1, B2, B3, B4;
        int bultos, cajas;
        double sobranteHarina, sobranteAceite;
        double ingresoHarina, ingresoAceite, ingresoTotal;

        // Entrada de datos
        System.out.print("Ingrese los kilogramos de harina (M): ");
        M = sc.nextDouble();

        System.out.print("Ingrese los litros de aceite (N): ");
        N = sc.nextDouble();

        System.out.print("Ingrese el precio de cada bulto de harina (B1): ");
        B1 = sc.nextDouble();

        System.out.print("Ingrese el precio de cada caja de aceite (B2): ");
        B2 = sc.nextDouble();

        System.out.print("Ingrese el precio por kg de harina al detal (B3): ");
        B3 = sc.nextDouble();

        System.out.print("Ingrese el precio por litro de aceite al detal (B4): ");
        B4 = sc.nextDouble();
        bultos = (int) (M / 24);
        sobranteHarina = M % 24;
        cajas = (int) (N / 15);
        sobranteAceite = N % 15;
        ingresoHarina = (bultos * B1) + (sobranteHarina * B3);
        ingresoAceite = (cajas * B2) + (sobranteAceite * B4);
        ingresoTotal = ingresoHarina + ingresoAceite;

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Bultos de harina: " + bultos);
        System.out.println("Kg de harina sobrantes: " + sobranteHarina);
        System.out.println("Cajas de aceite: " + cajas);
        System.out.println("Litros de aceite sobrantes: " + sobranteAceite);
        System.out.println("Ingreso por harina: Bs. " + ingresoHarina);
        System.out.println("Ingreso por aceite: Bs. " + ingresoAceite);
        System.out.println("Ingreso total: Bs. " + ingresoTotal);
        sc.close();
    }
}
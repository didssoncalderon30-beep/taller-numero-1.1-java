import java.util.Scanner;
public class Ejercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double X, Y, K;
        double costoCompra;
        double ganancia;
        double porcentajeGanancia;
        System.out.print("Ingrese la cantidad de naranjas: ");
        X = sc.nextDouble();
        System.out.print("Ingrese el precio por docena: ");
        Y = sc.nextDouble();
        System.out.print("Ingrese el dinero obtenido por la venta: ");
        K = sc.nextDouble();
        costoCompra = (X / 12) * Y;
        ganancia = K - costoCompra;
        porcentajeGanancia = (ganancia / costoCompra) * 100;
        System.out.println("Costo de compra: Bs. " + costoCompra);
        System.out.println("Ganancia: Bs. " + ganancia);
        System.out.println("Porcentaje de ganancia: " + porcentajeGanancia + "%");
    }
}
import java.util.Scanner;
public class Ejercicio12 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double matExamen, matT1, matT2, matT3;
    double fisExamen, fisT1, fisT2;
    double quiExamen, quiT1, quiT2, quiT3;
    double promedioMat;
    double promedioFis;
    double promedioQui;
    double promedioGeneral;
System.out.print("Nota del examen de Matemática: ");
        matExamen = sc.nextDouble();
System.out.print("Nota de la tarea 1 de Matemática: ");
        matT1 = sc.nextDouble();
System.out.print("Nota de la tarea 2 de Matemática: ");
        matT2 = sc.nextDouble();
System.out.print("Nota de la tarea 3 de Matemática: ");
        matT3 = sc.nextDouble();
System.out.print("Nota del examen de Física: ");
        fisExamen = sc.nextDouble();
System.out.print("Nota de la tarea 1 de Física: ");
fisT1 = sc.nextDouble();
System.out.print("Nota de la tarea 2 de Física: ");
        fisT2 = sc.nextDouble();
System.out.print("Nota del examen de Química: ");
quiExamen = sc.nextDouble();
System.out.print("Nota de la tarea 1 de Química: ");
        quiT1 = sc.nextDouble();
System.out.print("Nota de la tarea 2 de Química: ");
quiT2 = sc.nextDouble();
System.out.print("Nota de la tarea 3 de Química: ");
        quiT3 = sc.nextDouble();
        promedioMat = (matExamen * 0.90)
         + (((matT1 + matT2 + matT3) / 3) * 0.10);
        promedioFis = (fisExamen * 0.80)
         + (((fisT1 + fisT2) / 2) * 0.20);
        promedioQui = (quiExamen * 0.85)
         + (((quiT1 + quiT2 + quiT3) / 3) * 0.15);
        promedioGeneral = (promedioMat + promedioFis + promedioQui) / 3;
System.out.println("\n--- RESULTADOS ---");
System.out.println("Promedio de Matemática: " + promedioMat);
System.out.println("Promedio de Física: " + promedioFis);
System.out.println("Promedio de Química: " + promedioQui);
System.out.println("Promedio general: " + promedioGeneral);
    }
}

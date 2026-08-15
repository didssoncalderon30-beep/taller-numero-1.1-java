import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String nombre;
double horasNormales, pagoHora, horasExtras;
 double sueldoBase, pagoExtras;
double paroForzoso, politicaHabitacional, cajaAhorro;
 double asignacionAcademica, asignacionHijos, primaHogar;
int hijos;
 double totalAsignaciones, totalDeducciones, sueldoNeto;
System.out.print("Ingrese el nombre del trabajador: ");
nombre = sc.nextLine();
System.out.print("Ingrese las horas normales trabajadas: ");
 horasNormales = sc.nextDouble();
System.out.print("Ingrese el pago por hora normal: ");
 pagoHora = sc.nextDouble();
 System.out.print("Ingrese las horas extras trabajadas: ");
 horasExtras = sc.nextDouble();
 System.out.print("Ingrese el número de hijos: ");
 hijos = sc.nextInt();
sueldoBase = horasNormales * pagoHora;
pagoExtras = horasExtras * (pagoHora * 1.25);
paroForzoso = sueldoBase * 0.05;
 politicaHabitacional = sueldoBase * 0.02;
 cajaAhorro = sueldoBase * 0.07;
totalDeducciones = paroForzoso
+ politicaHabitacional
 + cajaAhorro;
        asignacionAcademica = 25000;
        asignacionHijos = hijos * 17300;
        primaHogar = 18000;
 totalAsignaciones = asignacionAcademica
                          + asignacionHijos
                          + primaHogar;
 sueldoNeto = sueldoBase
                   + pagoExtras
                   + totalAsignaciones
                   - totalDeducciones;
System.out.println("\n--- RESULTADOS ---");
System.out.println("Trabajador: " + nombre);
System.out.println("Sueldo base: " + sueldoBase);
System.out.println("Pago por horas extras: " + pagoExtras);
System.out.println("Total asignaciones: " + totalAsignaciones);
System.out.println("Total deducciones: " + totalDeducciones);
System.out.println("Sueldo neto: " + sueldoNeto);
    }
}

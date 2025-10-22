import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingrese la nota 1: ");
        double nota1 = scanner.nextDouble();
        System.out.println("Ingrese la nota 2: ");
        double nota2 = scanner.nextDouble();
        System.out.println("Ingrese la nota 3: ");
        double nota3 = scanner.nextDouble();

        double promedio = (nota1+nota2+nota3)/3;

        System.out.println("El promedio de las tres notas es: "+promedio);
    }
}

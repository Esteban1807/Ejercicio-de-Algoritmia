import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Cuantas notas ingresará?");
        int notas= scanner.nextInt();
        double SumaNotas=0;
        double Promedio=0;
        System.out.println("Ingrese las notas en orden");
        for (int i = 0; i < notas; i++) {
            double nota=scanner.nextDouble();
            SumaNotas+=nota;
            Promedio = SumaNotas/notas;
        }
        System.out.println("La nota final es: "+Promedio);
    }
}

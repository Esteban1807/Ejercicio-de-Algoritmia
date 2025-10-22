import java.util.Scanner;

public class Tabla {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Ingresa un numero:");
        int num = scanner.nextInt();
        System.out.println("Tablas de multiplicar:");
        for (int i = 0; i < 11; i++) {
            int producto=num*i;
            System.out.println(num+" X "+i+" = "+producto);
        }
    }
}

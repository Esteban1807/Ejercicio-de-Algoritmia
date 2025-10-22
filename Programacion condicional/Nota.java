import java.util.Scanner;

public class Nota {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la nota final del estudiante:");
        double nota = scanner.nextDouble();
        
        if (nota >4){
            System.out.println("Excelente");
        }else if (nota<3){
            System.out.println("Insuficiente");
        }else {
            System.out.println("Bueno");
        }
    }
}

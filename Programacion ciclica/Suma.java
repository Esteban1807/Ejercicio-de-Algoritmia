import java.util.Scanner;

public class Suma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Ingresa un numero");
        int num = scanner.nextInt();
        int suma=0;
        for (int i = 0; i<num+1; i++) {
            suma+=i;
            
        }
        System.out.println("Total de los "+num +" primeros numeros naturales es: "+suma);
    }
    
}

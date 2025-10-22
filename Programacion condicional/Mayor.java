import java.util.Scanner;

public class Mayor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Ingresa el primer numero:");
        double num1= scanner.nextDouble();
        System.out.println("Ingresa el segundo numero:");
        double num2= scanner.nextDouble();
        System.out.println("Ingresa el tercer numero:");
        double num3= scanner.nextDouble();

        if (num1==num2 || num1==num2){
            System.out.println("No hay un solo numero mayor");
        }else if (num1>num2 && num1>num3){
            System.out.println("El primer numero es mayor");
        } else if(num2>num3){
            System.out.println("El segundo numero es mayor");
        } else{
            System.out.println("El tercer numero es mayor");
        }
       
    }
}

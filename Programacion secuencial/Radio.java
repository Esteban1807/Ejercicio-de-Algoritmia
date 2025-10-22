import java.util.Scanner;

public class Radio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el Radio del circulo: ");
        double radio = scanner.nextDouble();

        double area= Math.PI*Math.pow(radio, 2);
        double perimetro= 2*Math.PI*radio;

        System.out.println("El area del circulo es: "+area);
        System.out.println("El perimetro del circulo es: "+perimetro);

        scanner.close();
    }
}       


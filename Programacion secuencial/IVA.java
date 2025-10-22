import java.util.Scanner;

public class IVA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Ingresa el valor del producto");
        double precio = scanner.nextDouble();

        double conIva= precio * 1.19;

        System.out.println("El precio sumandole el 19% del IVA es "+conIva);
    }
}

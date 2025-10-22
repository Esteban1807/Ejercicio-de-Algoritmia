import java.util.Scanner;

public class Descuento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Ingrese el total de la compra");
        float totalBruto= scanner.nextFloat();
        float totalNeto;

        if (totalBruto > 100000){
            totalNeto = totalBruto - (totalBruto*0.10f);
            System.out.println("Felicidades!!. Tu compra es superior a $100.000, acabas de obtener un 10% de descuento. \nEl total de tu compra es: "+totalNeto);
        } else{
            totalNeto=totalBruto;
            System.out.println("El total de tu compra es: "+totalNeto);
        }
    }
}

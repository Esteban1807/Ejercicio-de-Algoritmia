import java.util.*;

public class ContarAprobadas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de notas: ");
        int n = sc.nextInt();
        double[] notas = new double[n];
        int aprobadas = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            if (notas[i] >= 3.0) aprobadas++;
        }

        System.out.println("Aprobadas (≥ 3.0): " + aprobadas);
    }
}

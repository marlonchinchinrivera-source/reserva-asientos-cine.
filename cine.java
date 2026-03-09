import java.util.Scanner;

public class Cine {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[][] asientos = new int[3][4];

        System.out.println("Reserva de asiento en sala de cine");

        System.out.print("Ingrese fila (0 a 2): ");
        int f = entrada.nextInt();

        System.out.print("Ingrese columna (0 a 3): ");
        int c = entrada.nextInt();

        asientos[f][c] = 1;

        System.out.println("\nEstado de la sala:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }

        entrada.close();
    }
}

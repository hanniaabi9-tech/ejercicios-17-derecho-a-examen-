import java.util.Scanner;

public class atletas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = 5;
        String[][] atletas = new String[n][4]        double mejorTiempo = Double.MAX_VALUE;
        int indiceMejor = -1;
        for (int i = 0; i < n; i++) {
            System.out.println("Registro del atleta " + (i + 1));

            System.out.print("Nombre: ");
            atletas[i][0] = sc.nextLine();

            System.out.print("Apellido: ");
            atletas[i][1] = sc.nextLine();

            System.out.print("Especialidad (100 m, 200 m, etc.): ");
            atletas[i][2] = sc.nextLine();

            System.out.print("Tiempo registrado (segundos): ");
            atletas[i][3] = sc.nextLine();

            double tiempo = Double.parseDouble(atletas[i][3]);
            if (tiempo < mejorTiempo) {
                mejorTiempo = tiempo;
                indiceMejor = i;
            }

            System.out.println(); // Espacio entre registros
        }

        System.out.println("\n=== Tabla de atletas registrados ===");
        System.out.printf("%-10s %-10s %-12s %-10s\n", "Nombre", "Apellido", "Especialidad", 			"Tiempo (s)");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            if (i == indiceMejor) {
                System.out.printf("%-10s %-10s %-12s %-10s  <-- Mejor tiempo\n",
                        atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);
            } else {
                System.out.printf("%-10s %-10s %-12s %-10s\n",
                        atletas[i][0], atletas[i][1], atletas[i][2], atletas[i][3]);
            }
        }

        sc.close();
    }
}

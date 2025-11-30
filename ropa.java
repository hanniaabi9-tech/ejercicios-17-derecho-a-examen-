import java.util.Scanner;

public class ropa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] articulos = new String[3][3];
        for (int i = 0; i < articulos.length; i++) {
            System.out.println("Registro del artículo " + (i + 1));

            System.out.print("Artículo (Camisa, Zapato, Pantalón): ");
            articulos[i][0] = sc.nextLine();

            System.out.print("Talla: ");
            articulos[i][1] = sc.nextLine();

            System.out.print("Color: ");
            articulos[i][2] = sc.nextLine();

            System.out.println(); // Espacio entre registros
        }

        System.out.println("\n=== Tabla de artículos registrados ===");
        System.out.printf("%-10s %-10s %-10s\n", "Artículo", "Talla", "Color");
        System.out.println("---------------------------------------");

        for (int i = 0; i < articulos.length; i++) {
            System.out.printf("%-10s %-10s %-10s\n", 
                articulos[i][0], articulos[i][1], articulos[i][2]);
        }

        sc.close();
    }
}

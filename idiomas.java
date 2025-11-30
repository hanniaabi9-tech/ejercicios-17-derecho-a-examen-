import java.util.Scanner;
	public class idiomas{
	public static void main (String args[]){
	Scanner sc = new Scanner(System.in);
	
	int[][] alumnos = new int[3][4];
	System.out.println("registra el nuvel y el idioma de 12 estudiantes");
	
	for (int i = 1; i <= 12; i++) {
	System.out.println("estudiante" + i);
	
	System.out.println("ingresa el nuvel (0 = básico, 1= medio 3= muy avanzado):");
	int nivel = sc.nextInt();
	while (nivel < 0 || nivel > 2){
	System.out.println("nivel invalido, ingresa 0, 1 o 2  :");
	nivel = sc.nextInt();
	}
	System.out.println ("ingresa el idioma (0 = ingles, 1 = francés, 2 = alemán, 3 = ruso):");
	int idioma = sc.nextInt();
	
	while (idioma < 0 || idioma > 3){
	System.out.println("Idioma invalido, ingresa 0,1,2,3:");
	idioma = sc.nextInt();
}
alumnos[nivel][idioma]++;
	}
System.out.println("matriz del alumno por nivel e idioma");
	for (int i = 0; i < 3; i++){
	for (int j = 0; j < 4; j++){
	System.out.println(alumnos[i][j]+ "");

}
System.out.println();
	}
sc.close();
}
}
	
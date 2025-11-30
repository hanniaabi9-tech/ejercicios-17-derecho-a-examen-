import java.util.Scanner;
	public class calif6estudiantes{
	public static void main (String args[]){
	Scanner sc = new Scanner(System.in);
	double[] calificaciones = new double[6];
	double suma = 0;
	for (int i=0; i < 6; i++){
	System.out.println("ingresa la calificación del estudiante" + (i+1) + ":");
	calificaciones[i] = sc.nextDouble();
	suma += calificaciones[i];
	}
	double promedio = suma/6;
	System.out.println("calificaciones capturadas");   
	for (int i = 0; i < 6; i++){
	System.out.println("estudiante" + (i+1) + ":" + calificaciones[i]);
	}
	System.out.println("promedio general del grupo:" + promedio);
	
	sc.close();


	}
}
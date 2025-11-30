import java.util.Scanner;
 public class calificaciones {
	public static void main (String args[]){

	Scanner sc = new Scanner(System.in);
	int aprobados = 0;
	int reprobados = 0;
	int suma = 0;
	
	for (int i = 1; i <= 5; i++){
	System.out.println("ingresa la calificación del alumno" + i + ":");
	int calificacion = sc.nextInt();
	suma = suma + calificacion;
	
	if(calificacion >= 6) {
		aprobados++;
	} else {
		reprobados++;
	}
}
	double promedio = suma/5.0;
	System.out.println("el total de aprobados es:" + aprobados);
	System.out.println("el total de reprobados es:" + reprobados);
	System.out.println("promedio del grupo:" + promedio);
	}	
}
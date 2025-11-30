import java.util.Scanner;
	public class sueldoempleado{
	public static void main (String args[]){
	Scanner sc = new Scanner(System.in);
	String[] nombres = new String[4];
	double[][] sueldos = new double[4][3];
	double[] totalempleado = new double[4];
	
	double totalgeneral = 0;
	String nombremayor = "";
	double mayoringreso = 0;
	
	for (int i = 0; i < 4; i++){
	System.out.println("ingresa el nombre del empleado" + (i + 1)+ ":");
	nombres[i] = sc.next();
	System.out.println("ingresa los sueldos de los últimos 3 meses:");
	double suma = 0;
	for(int j = 0; j < 3; j++) {
	sueldos[i][j] = sc.nextDouble();
	suma += sueldos[i][j];
	}
	totalempleado[i] = suma;
	totalgeneral += suma;
	
	if (suma > mayoringreso) {
	mayoringreso = suma;
	nombremayor = nombres[i];
	}
}
	System.out.println("totales de cada empleado");
	for (int i = 0; i < 4; i++) {
	System.out.println(nombres[i]+ ":" + totalempleado[i]);
}
	System.out.println("total pagado en sueldo (3 meses):" + totalgeneral);
	System.out.println("empleado con mayor ingreso acumulado:");
	System.out.println(nombremayor + "con" + mayoringreso);
	sc.close();
	}
}
	
	
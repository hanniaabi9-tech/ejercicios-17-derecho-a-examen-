import java.util.Scanner;
	public class ventassemana {
	public static void main (String []args){
	
	Scanner sc = new Scanner(System.in);
	double[] ventas = new double[7];
	double total = 0;
	double mayor = 0;
	int diamayor = 0;
	
	for (int i = 0; i < 7; i++) {

	System.out.println("ingresa la venta del dia" + (i + 1) + ":");
	ventas[i] = sc.nextDouble();
	
	total += ventas[i];
	if (ventas[i] > mayor) {
	mayor = ventas[i];
	diamayor = i + 1;
	}
}
	System.out.println("venta total de la semana:" + total);
	System.out.println("el dia con mayor venta fue el dia" + diamayor + "con" + mayor);
	
	sc.close();
	}
}
	
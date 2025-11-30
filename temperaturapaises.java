import java.util.Scanner;
	public class temperaturapaises {
	public static void main (String args[]){
	Scanner sc = new Scanner(System.in);
	
	String[] paises = new String[4];
	double[][] temperaturas = new double[4][3];
	double[] promedio = new double[4];
	
	for (int i = 0; i < 4; i++) {
	System.out.print("ingresa el nombre del país" + (i + 1) + ":");
	paises[i] = sc.next();
	System.out.println("ingresa sus 3 temperaturas mensuales:");
	double suma = 0;
	for (int j = 0; j < 3; j++) {
	System.out.print("temperatura del mes" + (j+1) + ":");
	temperaturas[i][j] = sc.nextDouble();
	suma += temperaturas[i][j];
	
	}
	promedio[i] = suma/3;
	}
	System.out.println("temperaturas registradas");
	for (int x = 0; x < 4; x++){
	System.out.print(paises[x] + ":");
	for (int j = 0; j < 3; j++) {
	System.out.print(temperaturas[x][j] + " ");
	}
	System.out.println();
	}
	
	System.out.println ("temperatura media trimestral");
	for (int k = 0; k < 4; k++) {
	System.out.println(paises[k] + ":" + promedio[k]);
	}

	double mayor = promedio[0];
	String paismayor = paises[0];
	
	for (int i = 1; i < 4; i++){
	if (promedio[i] > mayor) {
	mayor = promedio [i];
	paismayor = paises[i];
	}
}	
	System.out.println("el país con mayor temperatura media trimestral es:" + paismayor + "con" +mayor);
	sc.close();
	}
}

	
import java.util.Scanner;
	public class buscarnumero {
	public static void main (String args[]){
	Scanner sc = new Scanner(System.in);
	int[] numeros = new int [8];
	for (int i = 0; i < 8; i++) {
	System.out.println("ingresa el numero" + (i+1) + ":");
	numeros[i] = sc.nextInt();
	}
	System.out.println("ingresa un numero para buscar:");
	int buscar = sc.nextInt();
	boolean existe = false;
	for (int i = 0; i < 8; i++) {
	if (numeros[i] == buscar) {
	existe = true;
	}
	}
	if (existe == true) {
	System.out.println("el numero si eciste en el arreglo");
	} else {
	System.out.println("el numero no existe en el arreglo");
	}
	sc.close();
	}	
}
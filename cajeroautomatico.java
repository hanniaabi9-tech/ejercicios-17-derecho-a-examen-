import java.util.Scanner;
	public class cajeroautomatico {
	public static void main(String args[]){

	Scanner teclado = new Scanner(System.in);
	double saldo = 5000;
	String seguir = "s";
	while (seguir.equals("s")){
	
	System.out.println("tu saldo es:" +saldo);
	System.out.print("ingresa el monto que quieres retirar");
	double retiro = teclado.nextDouble();
	if (retiro <= saldo){
	saldo = saldo-retiro;
	System.out.println("Retiro realizado y ahora tu saldo es" +saldo);
	} else {
	System.out.println("saldo insuficiente");
	}
	System.out.print("quieres retirar otra vez? (s/n): ");
	seguir = teclado.next(). toLowerCase();
	}
	System.out.println("Gracias por usar el cajero");
	}
}
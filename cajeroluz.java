import java.util.Scanner;
	public class cajeroluz{
	public static void main (String args[]){

	Scanner sc = new Scanner (System.in);
	double adeudo = 1000.00;
	int opcion;
	String continuar = "si";
	while (continuar.equals("si")){
	
	
	System.out.println ("Opción 1---CONSULTA---");
	System.out.println ("Opción 2---PAGO DEL MES---");
	System.out.println ("opcion 3---pago de adeudo---");
	System.out.println ("opcion 4--- salir---");
	
	opcion= sc.nextInt();
	switch (opcion){

	case 1: System.out.println("Su adeudo es de" + adeudo);
	break;
	
	case 2: System.out.println("el pago de este mes realizado");
		System.out.println("su adeudo ahora es de" + adeudo);
	break;
	
	case 3: System.out.println("pago de adeudo realizado");
		adeudo=0;
		System.out.println("su adeudo ahora es de" + adeudo);
	break;
	
	case 4: System.out.println("Gracias por su pago/consulta");
	return;
	default:
	System.out.println ("Opcion no valida");
}	
	System.out.println("Desea realizar otra operacion (si/no)");
	continuar = sc.next();
}
	System.out.println("gracias por usar el cajero, hasta luego :D");
}
}
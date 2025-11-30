public class ahorro {
	public static void main (String args[]){
	double ahorro = 0;
	double deposito = 500;
	double interes = 0.09;
	
	for(int mes = 1; mes <= 12; mes++){
	ahorro += deposito;
	ahorro += ahorro * interes;
	System.out.println("mes" + mes + ":" + ahorro);
	}
	System.out.println("total ahorrado al final del año");
	}
}
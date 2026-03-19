package TrabajoDeNadia;

public class Main {
	public static void main(String[] args) {
		
		Cliente persona1 = new Cliente(1263757, "Maria", "Solar",118378238, "Mariasolar231@gmail.com","Esteban Echeverria 123","ns",1407,467,'A',"VISA","premium",78575677,15000.6, 45000.6);
		//int dni, String nombre, String apellido, int telefono, String mail, String direccion,
		//String localidad, int codigoPostal, int claveSeguridad, char categoria, String tipoTarjeta,
		//String billetera,int NumeroTarjeta, double saldoEnCuenta, double deudaTarjeta
		
		System.out.println("----------------------------------------------------------------");
		
		persona1.setNombre("Juana");
		persona1.setDeudaTarjeta(persona1.getDeudaTarjeta()+5000);
		persona1.setSaldoEnCuenta(persona1.getSaldoEnCuenta()*1.10);
		persona1.setSaldoEnCuenta(persona1.getSaldoEnCuenta()- persona1.getDeudaTarjeta());
		
		System.out.println(persona1.Mostrardatos());
		
		
		
		
		
		
		
		
		
		
		
	}
	

 	
}

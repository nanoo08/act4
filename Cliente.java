package TrabajoDeNadia;

public class Cliente {

	 	 int dni;
		 String nombre;
		 String apellido;

		    // Contacto
		    int telefono;
		    String mail;
		    String direccion;
		    String localidad;
		    int codigoPostal;

		    // Seguridad
		    int claveSeguridad;

		    // Categoría
		    char categoria; // 'A', 'B', 'C', 'D' o 'E'

		    // Tarjeta
		    String tipoTarjeta; // VISA o MASTER
		    String billetera;
		    int NumeroTarjeta;

		    // Billetera
		    double saldoEnCuenta;
		    double deudaTarjeta;
		    
		    
			public Cliente() {
				
			}


			public Cliente(int dni, String nombre, String apellido, int telefono, String mail, String direccion,
					String localidad, int codigoPostal, int claveSeguridad, char categoria, String tipoTarjeta,
					String billetera,int NumeroTarjeta, double saldoEnCuenta, double deudaTarjeta) {
				super();
				this.dni = dni;
				this.nombre = nombre;
				this.apellido = apellido;
				this.telefono = telefono;
				this.mail = mail;
				this.direccion = direccion;
				this.localidad = localidad;
				this.codigoPostal = codigoPostal;
				this.claveSeguridad = claveSeguridad;
				this.categoria = categoria;
				this.tipoTarjeta = tipoTarjeta;
				this.billetera = billetera;
				this.NumeroTarjeta = NumeroTarjeta;
				this.saldoEnCuenta = saldoEnCuenta;
				this.deudaTarjeta = deudaTarjeta;
				
			}


			public int getDni() {
				return dni;
			}


			public void setDni(int dni) {
				this.dni = dni;
			}


			public String getNombre() {
				return nombre;
			}


			public void setNombre(String nombre) {
				this.nombre = nombre;
			}


			public String getApellido() {
				return apellido;
			}


			public void setApellido(String apellido) {
				this.apellido = apellido;
			}


			public int getTelefono() {
				return telefono;
			}


			public void setTelefono(int telefono) {
				this.telefono = telefono;
			}


			public String getMail() {
				return mail;
			}


			public void setMail(String mail) {
				this.mail = mail;
			}


			public String getDireccion() {
				return direccion;
			}


			public void setDireccion(String direccion) {
				this.direccion = direccion;
			}


			public String getLocalidad() {
				return localidad;
			}


			public void setLocalidad(String localidad) {
				this.localidad = localidad;
			}


			public int getCodigoPostal() {
				return codigoPostal;
			}


			public void setCodigoPostal(int codigoPostal) {
				this.codigoPostal = codigoPostal;
			}


			public int getClaveSeguridad() {
				return claveSeguridad;
			}


			public void setClaveSeguridad(int claveSeguridad) {
				this.claveSeguridad = claveSeguridad;
			}


			public char getCategoria() {
				return categoria;
			}


			public void setCategoria(char categoria) {
				this.categoria = categoria;
			}


			public String getTipoTarjeta() {
				return tipoTarjeta;
			}


			public void setTipoTarjeta(String tipoTarjeta) {
				this.tipoTarjeta = tipoTarjeta;
			}
			


			public String getBilletera() {
				return billetera;
			}


			public void setBilletera(String billetera) {
				this.billetera = billetera;
			}
			
			public int getNumeroTarjeta() {
				return NumeroTarjeta;
			}


			public void setNumeroTarjeta(int NumeroTarjeta) {
				this.NumeroTarjeta = NumeroTarjeta;
			}


			public double getSaldoEnCuenta() {
				return saldoEnCuenta;
			}


			public void setSaldoEnCuenta(double saldoEnCuenta) {
				this.saldoEnCuenta = saldoEnCuenta;
			}


			public double getDeudaTarjeta() {
				return deudaTarjeta;
			}


			public void setDeudaTarjeta(double deudaTarjeta) {
				this.deudaTarjeta = deudaTarjeta;
			}


		
			public String Mostrardatos() {
			    return "Cliente [\n" +
			           "  dni=" + dni + ",\n" + 
			           "  nombre=" + nombre + ",\n" + 
			           "  apellido=" + apellido + ",\n" + 
			           "  telefono=" + telefono + ",\n" + 
			           "  mail=" + mail + ",\n" + 
			           "  direccion=" + direccion + ",\n" + 
			           "  localidad=" + localidad + ",\n" + 
			           "  codigoPostal=" + codigoPostal + ",\n" + 
			           "  claveSeguridad=" + claveSeguridad + ",\n" + 
			           "  categoria=" + categoria + ",\n" + 
			           "  tipoTarjeta=" + tipoTarjeta + ",\n" + 
			           "  Billetera=" + billetera + ",\n" + 
			           "  NumeroTarjeta=" + NumeroTarjeta + ",\n" + 
			           "  saldoEnCuenta=" + saldoEnCuenta + ",\n" + 
			           "  deudaTarjeta=" + deudaTarjeta + "\n" + 
			           "]";
			}


			
			
			
			
			
			
		    
		    
	
}



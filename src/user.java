
public class user {
	
	String user;
	String password;
	boolean status;
	
	public user() {
		user = "";
		password = "";
		status = false;
	}
	
	public user (String a, String b, boolean c) {
		
		this.user = a;
		this.password = b;
		this.status = c;
	}
	
	 public void validate() {
		 if(this.user.equals("admin") && this.password.equals("admin123")) {
			System.out.println("Bienvenido admin");
			status = true;
		 }else {
			 System.out.println("Usuario o contraseña incorrectos intente de nuevo");
		 }
	     
	    }
}

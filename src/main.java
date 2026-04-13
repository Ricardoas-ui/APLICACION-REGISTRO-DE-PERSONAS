import java.util.Scanner;
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		user administrador = new user();
		int tamaño = 0;
		person []persons = null;
		
		while(administrador.status == false) {
			System.out.println("Ingrese su usuario: ");
			administrador.user = sc.nextLine();
			System.out.println("Ingrese su contraseña: ");
			administrador.password = sc.nextLine();
			
			administrador.validate();
		}
		
		char opcion;
		do {
			System.out.println("\n--- MENÚ ---");
            System.out.println("[r] Registro");
            System.out.println("[n] Lista x nombres");
            System.out.println("[s] Buscar");
            System.out.println("[u] Actualizar");
            System.out.println("[x] Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.next().charAt(0);
            
            switch(opcion){
            	
            	case 'r':
            		System.out.println("Ingrese el numero de registros: ");
            		tamaño = sc.nextInt();
            		persons = new person[tamaño];
            		
            		for(int i=0 ; i< tamaño; i++) {
            			persons[i] = new person();
            			System.out.println("Ingrese el nombre de la persona" + i + " : ");
            			sc.nextLine();
            			persons[i].name = sc.nextLine();
            			System.out.println("Ingrese la edad de la persona" + i + " : ");
            			persons[i].age = sc.nextInt();
            			System.out.println("Ingrese el numero telefonico de la persona" + i + " : ");
            			persons[i].phone = sc.nextLong();
            			System.out.println("Ingrese el DNI de la persona" + i + " : ");
            			persons[i].dni = sc.nextInt();
            		}break;
            	
            	case 'n':
            		for(person p: persons) {
            			System.out.println(p.name);
            		}
            		break;
            	
            	case 's':
            		System.out.println("ingrese el DNI del usuario: ");
            		int dniFind = sc.nextInt();
            		boolean find = false;
            		for(person p:persons) {
            			if(p.dni == dniFind) {
            				System.out.println("Usuario encontrado:\n" + p.info());
            				find = true;
            				break;
            			}
            		}
            		if(find != true) {
            			System.out.println("Usuario no encontrado");
            		}break;
            		
            	case 'u':
            		System.out.println("Ingrese el DNI del registro que desea actualizar: ");
            		int dniFind2 = sc.nextInt();
            		boolean find2 = false;
            		for(person p:persons) {
            			if(p.dni == dniFind2) {
            				System.out.println("Ingrese el nuevo nombre: ");
            				sc.nextLine();
            				p.name = sc.nextLine();
            				System.out.println("Ingrese la nueva edad: ");
            				p.age = sc.nextInt();
            				System.out.println("Ingrese el nuevo numero telefonico: ");
            				p.phone = sc.nextLong();
            				System.out.println("Registro actualizado");
            				find2 = true;
            				break;
            			}
            		}
            		if(find2 != true) {
            			System.out.println("Usuario no encontrado");
            		} break;
            		
            	case 'x':
            		System.out.println("Saliendo...");
            		break;
            		
            	default: 
            		System.out.println("Opcion invalida");            		
            		
            }
		} while (opcion != 'x');
		
		sc.close();

	}
}

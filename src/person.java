
public class person {
	public String name;
	public int age;
	public long phone;
	public int dni;
	
	public person() {
		
		name="";
		age= 0;
		phone = 0L;
		dni= 0;
	}
	
	public person(String a, int b, long c, int d) {
		
		this.name = a;
		this.age= b;
		this.phone= c;
		this.dni= d;
	}
	public String info() {
		return String.format("%s | %d años | (+593)%d | %d", name, age,phone,dni);
	}

}

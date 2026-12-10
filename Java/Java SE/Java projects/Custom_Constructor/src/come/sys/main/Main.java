package come.sys.main;

import come.sys.Person;

public class Main {

	public static void main(String[] args) {
		
		Person p1 = new Person("Cikolino" , "Del destino", 27);
		
		System.out.println(p1.getFirstName() + " " + p1.getLastName() + " " + p1.getAge());
		System.out.println(p1.toString());
		Person p2 = new Person("Cikolino" , "Del destino", 27);
		System.out.println(p1.equals(p2));
		
		
	}

}
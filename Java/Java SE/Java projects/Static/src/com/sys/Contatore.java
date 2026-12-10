package com.sys;

public class Contatore {
	//variabile di istanza, senza usare parola chiave static
	private static int contatore;
	// diventa di classe solo se si usa la parola static (shared)
	
	 
	//Metodo di istanza
	public void aumenta() {
		System.out.println(contatore += 1);
	}

	
	
	// Metodo di classe
	public static void conta() {
		System.out.println(contatore += 1);
	}
	

	
	
}




package com.sys.main;

import com.sys.Contatore;

public class Main {

	public static void main(String[] args) {
		Contatore cont = new Contatore();
		cont.aumenta();
		Contatore cont2 = new Contatore();
		cont2.aumenta();
		
		// Fattibile poichè conta è segnato con la parola chiave static nella classe 
		Contatore.conta();
		
		 
		
	}

}

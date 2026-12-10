package com.sys.main;

import com.sys.AgeVerifier;
import com.sys.BadAgeException;
import com.sys.Operazione;

public class Main {

	public static void main(String[] args) throws BadAgeException {
		Operazione operazione = new Operazione();
		
		/*
		
		try {
			
			operazione.divisione(5, 0);
		}
		
		catch(Exception ex) {
			ex.printStackTrace();
			
		}
	
		
	*/
		
		
		AgeVerifier ageVerify = new AgeVerifier();
		
		ageVerify.veryfyAge(15);
		
		
		
		
	}

}

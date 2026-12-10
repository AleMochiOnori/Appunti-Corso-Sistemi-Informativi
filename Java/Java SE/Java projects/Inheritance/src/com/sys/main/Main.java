package com.sys.main;

import com.sys.Person;
import com.sys.Studente;
import com.sys.Studente_lavoratore;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person persona = new Person();
		persona.cammina();
		persona.dorme();
		persona.mangia();
		
		
		Studente studente = new Studente();
		studente.cammina();
		studente.dorme();
		studente.studia();
		
		
		Studente_lavoratore studenteLavoratore = new Studente_lavoratore();
		studenteLavoratore.dorme();
		studenteLavoratore.cammina();
	}

}

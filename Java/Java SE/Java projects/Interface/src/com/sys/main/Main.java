package com.sys.main;
import com.sys.Docente;
import com.sys.DocenteJava;
import com.sys.DocenteMicrosoft;

public class Main {
	public static void main(String[] args) {
		
		DocenteJava docenteJava = new DocenteJava();
		DocenteMicrosoft docenteMicrosoft = new DocenteMicrosoft();
		docenteJava.spiegaArchitettura();
		docenteJava.spiegaFramework();
		docenteJava.spiegaLinuaggio();
		docenteMicrosoft.spiegaArchitettura();
		docenteMicrosoft.spiegaFramework();
		docenteMicrosoft.spiegaLinuaggio();
		
		
		Docente docenteJava1 = new DocenteJava();
		docenteJava1.spiegaLinuaggio();
		
		
		
		
	}
}

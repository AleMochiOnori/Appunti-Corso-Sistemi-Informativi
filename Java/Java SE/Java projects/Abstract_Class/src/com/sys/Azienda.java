package com.sys;

public abstract class Azienda {
	
	public abstract void assume();
	public abstract void produce();
	
	public void fattura() {
		System.out.println("Fattura con iva al 22% ");
	}
	
	
}
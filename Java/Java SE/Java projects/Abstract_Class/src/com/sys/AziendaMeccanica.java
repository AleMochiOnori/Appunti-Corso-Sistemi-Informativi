package com.sys;

public class AziendaMeccanica extends Azienda {
	
	@Override 
	public void produce() {
		System.out.println("produce automobili");
	}
	
	@Override 
	public void assume() {
		System.out.println("assume meccanici");
	}
	
	
	
}

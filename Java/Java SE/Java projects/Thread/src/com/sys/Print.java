package com.sys;

public class Print extends Thread {
	
	public synchronized void run() {
		
		
		/*
		 * risorsa che verrà condivisa da più thread (è una specifica che la risorsa condivisa sia rappresentata dall'override del metodo
		 * pulic void run() esposto dall'interfaccia Runnale implementata dall' API Thread
		 */
		
		for (int i = 0 ; i < 3; i++) {
			System.out.println(Thread.currentThread().getName() + " is running");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	
}

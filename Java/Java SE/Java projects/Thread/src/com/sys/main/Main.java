package com.sys.main;

import com.sys.Print;

public class Main {

	public static void main(String[] args) {
		
		
		
		
//		voglia mo istanziare più Thread che accedano in modalità concorrente alla risorsa condivisa rappresentata dal metodo run
//		di cui abbiamo fatto l'ovverride nella classe Thread
		
//		Come facciamo?
		
		
//		1) occorre istanziare la classe nella quale risiede la risorsa condivisa 
//		2) istanziare i Thread utilizzando L'API Thread e passando come argomento del costruttore la refernce della classe nelal quale risiede la risorsa condivisa
				
		
		
		
		
		Print print = new Print();
		Thread t1 = new Thread(print);//New (allocato nell'heap ma anche nel Thread pool contenuto nel Thread scheduler)
		Thread t2 = new Thread(print);//NEW
		
		t1.start();
		t2.start();
		
		// I Thread in stato runnable 
		

	}

}

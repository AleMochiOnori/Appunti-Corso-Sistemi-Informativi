package come.sys.main;

import com.sys.BaseballNews;
import com.sys.SoccerNews;
import com.sys.Sport;

//import com.sys.Operazione;

public class Main {

	public static void main(String[] args) {
		
		Sport baseball = () -> System.err.println("Welcome to baseball"); ;
		baseball.welcome();
		Sport soccer = () ->  System.out.println("Welcome to soccer");
		soccer.welcome();
		Sport.soccerNews();
		baseball.baseballNews();
		
		
		
		
		
		/*
		 * 
		 * 
		 * 
		 * 
		 * 
		Operazione somma  = (x,y)-> x + y;
		Operazione sottrazione  = (x,y)-> x - y;
		Operazione moltiplicazione  = (x,y)-> x * y;
		Operazione divisione  = (x,y)-> x / y;
		
		//Dichiarando una variabile di tipo interfaccia funzionale ed assegnando la variabile ad una funzione anonima si ottiene l'implementazione del l'unico
		// metodo astratto dichiarato dall'interfaccia funzionale
		
		
		somma.operazione(3,4);
		
		
		try {
			divisione.operazione(5, 5);
		}
		catch(ArithmeticException ex) {
			ex.printStackTrace();
		}
		
		finally {
			System.out.println("tu qui arrivi comunque");
		}
		
		
		*/
		
		

	/*	
	 * 
	 * SoccerNews soccer = new SoccerNews();
		
		soccer.welcomePrint();
		soccer.soccerNews();
		
		
		BaseballNews baseball = new BaseballNews();
		
		baseball.welcomePrint();
		baseball.baseballNews();
		
		
		*/


	}

}

package com.sys;

public class SoccerNews {
	
	Sport soccer = () ->  System.out.println("Welcome at soccer news");
	
	public void welcomePrint() {
		soccer.welcome();
	}
	
	public void soccerNews() {
		Sport.soccerNews();
	}
}

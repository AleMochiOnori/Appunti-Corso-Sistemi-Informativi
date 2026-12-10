package com.sys;
@FunctionalInterface
public interface Sport {
	
	public void welcome();
	
	public static void soccerNews() {
		System.out.println("soccerNews");
	}
	
	public default void baseballNews() {
		
		System.out.println("baseballNews");
	}
	
	
	
}

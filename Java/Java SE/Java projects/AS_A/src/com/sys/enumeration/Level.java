package com.sys.enumeration;

public enum Level {
	
	low(1),
	medium(2),
	high(3);
	
	private int value;

	Level(int value) {
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}
	
	
	
	
	
}

package com.sys;

import java.util.Objects;

public class LegalAddress {
	
	private String street;
	private String civicNumber;
	private String city;
	private String postalCode;
	
	
	
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCivicNumber() {
		return civicNumber;
	}
	public void setCivicNumber(String civicNumber) {
		this.civicNumber = civicNumber;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPostalCode() {
		return postalCode;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(city, civicNumber, postalCode, street);
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LegalAddress other = (LegalAddress) obj;
		return Objects.equals(city, other.city) && Objects.equals(civicNumber, other.civicNumber)
				&& Objects.equals(postalCode, other.postalCode) && Objects.equals(street, other.street);
	}
	@Override
	public String toString() {
		return "LegalAddress [street=" + street + ", civicNumber=" + civicNumber + ", city=" + city + ", postalCode="
				+ postalCode + "]";
	}
	public LegalAddress(String street, String civicNumber, String city, String postalCode) {
		super();
		this.street = street;
		this.civicNumber = civicNumber;
		this.city = city;
		this.postalCode = postalCode;
	}
	
	
	
}

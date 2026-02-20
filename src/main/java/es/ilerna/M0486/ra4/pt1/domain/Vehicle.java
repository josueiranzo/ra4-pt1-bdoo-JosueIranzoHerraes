package es.ilerna.M0486.ra4.pt1.domain;

public abstract class Vehicle {
	
	private int id;
	private String brand;
	private int year;
	private float price;
	
	public Vehicle() {
		super();
	}
	
	public Vehicle(String brand, int year, float price) {
		super();
		this.brand = brand;
		this.year = year;
		this.price = price;
	}
	
	public int getId() {
		return id;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public int getYear() {
		return year;
	}
	
	public void setYear(int year) {
		this.year = year;
	}
	
	public float getPrice() {
		return price;
	}
	
	public void setPrice(float price) {
		this.price = price;
	}
}

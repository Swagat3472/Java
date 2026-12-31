package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class DiningTable extends Table {
	private String food;	
	
	public DiningTable(String food) {
		super();
		this.food = food;
	}
	public DiningTable() {
		// TODO Auto-generated constructor stub
	}
	public DiningTable(String type, double price) {
		super(type, price);
		// TODO Auto-generated constructor stub
	}
	
	public String getFood() {
		return food;
	}
	public void setFood(String food) {
		this.food = food;
	}
	public void acceptData(Scanner sc) {
		super.acceptData(sc);
		System.out.println("Enter Food Name : ");
		this.setFood(sc.next());
	}
	@Override
	public String toString() {
		return super.toString()+"DiningTable [food=" + food + "]";
	}
	
	

}

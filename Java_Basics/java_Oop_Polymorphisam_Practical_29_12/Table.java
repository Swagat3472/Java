package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Table {
		private String type;
		private double price;
		public Table() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Table(String type, double price) {
			super();
			this.type = type;
			this.price = price;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		
		public void acceptData(Scanner sc) {
			System.out.println("Enter Type of Table : ");
			this.setType(sc.next());
			System.out.println("Enter price of Table : ");
			this.setPrice(sc.nextDouble());
			
		}
		@Override
		public String toString() {
			return "Table [type=" + type + ", price=" + price + "]";
		}
		
		
}

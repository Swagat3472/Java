package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Rectangle extends GeoShape {
		private double length;
		private double breath;
		public Rectangle() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Rectangle(String color, boolean filled) {
			super(color, filled);
			// TODO Auto-generated constructor stub
		}
		public Rectangle(double length, double breath) {
			super();
			this.length = length;
			this.breath = breath;
		}
		public double getLength() {
			return length;
		}
		public void setLength(double length) {
			this.length = length;
		}
		public double getBreath() {
			return breath;
		}
		public void setBreath(double breath) {
			this.breath = breath;
		}
		public void acceptData(Scanner sc) {
			super.acceptData(sc);
			System.out.print("Enter Length of Rectangle : ");
			this.setLength(sc.nextDouble());
			System.out.print("Enter Breath of Rectangle : ");
			this.setBreath(sc.nextDouble());
		}
		
		public void showData() {
			super.showData();
			System.out.println("Area of Rectangle is : "+getLength()*getBreath());
		}
		
}

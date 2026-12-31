package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Circle extends GeoShape {
			private double radius;

			public Circle() {
				super();
				// TODO Auto-generated constructor stub
			}

			public Circle(String color, boolean filled) {
				super(color, filled);
				// TODO Auto-generated constructor stub
			}

			public Circle(double radius) {
				super();
				this.radius = radius;
			}

			public double getRadius() {
				return radius;
			}

			public void setRadius(double radius) {
				this.radius = radius;
			}
			
			public void acceptData(Scanner sc) {
				super.acceptData(sc);
				System.out.print("Enter radius of Circle : ");
				this.setRadius(sc.nextDouble());
			}
			public double area() {
				double ar = (getRadius()*getRadius())*3.14;
				return ar;
			}
			public void showData() {
				super.showData();
				System.out.println("Radius of circle is : "+getRadius());
				System.out.println("Area of circle is : "+area());
				
			}
}

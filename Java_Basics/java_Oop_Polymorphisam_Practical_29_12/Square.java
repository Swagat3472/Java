package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Square extends GeoShape {
			private double sidelengh;

			public Square() {
				super();
				// TODO Auto-generated constructor stub
			}

			public Square(String color, boolean filled) {
				super(color, filled);
				// TODO Auto-generated constructor stub
			}

			public Square(double sidelengh) {
				super();
				this.sidelengh = sidelengh;
			}

			public double getSidelengh() {
				return sidelengh;
			}

			public void setSidelengh(double sidelengh) {
				this.sidelengh = sidelengh;
			}
			public void acceptData(Scanner sc) {
				super.acceptData(sc);
				System.out.print("Enter Length of side : ");
				this.setSidelengh(sc.nextDouble());
			}
			public void showData() {
				super.showData();
				System.out.println("Area of Square is : "+getSidelengh()*getSidelengh());
				System.out.println("Perimeter of Square is : "+4* getSidelengh());
			}
}

package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Triangle extends GeoShape {
			private double side1;
			private double side2;
			private double side3;
			public Triangle() {
				super();
				// TODO Auto-generated constructor stub
			}
			public Triangle(String color, boolean filled) {
				super(color, filled);
				// TODO Auto-generated constructor stub
			}
			public Triangle(double side1, double side2, double side3) {
				super();
				this.side1 = side1;
				this.side2 = side2;
				this.side3 = side3;
			}
			public double getSide1() {
				return side1;
			}
			public void setSide1(double side1) {
				this.side1 = side1;
			}
			public double getSide2() {
				return side2;
			}
			public void setSide2(double side2) {
				this.side2 = side2;
			}
			public double getSide3() {
				return side3;
			}
			public void setSide3(double side3) {
				this.side3 = side3;
			}
			public void acceptData(Scanner sc) {
				super.acceptData(sc);
				System.out.print("Enter Length of 1st side : ");
				this.setSide1(sc.nextDouble());
				System.out.print("Enter Length of 2nd side : ");
				this.setSide2(sc.nextDouble());
				System.out.print("Enter Length of 3ed side : ");
				this.setSide3(sc.nextDouble());
			}
			public boolean isRightAngleTriangle() {
				if((getSide1()*getSide1())+(getSide2()*getSide1())==(getSide3()*getSide3())
						||(getSide1()*getSide1())+(getSide3()*getSide3())==(getSide2()*getSide2())
						||(getSide3()*getSide3())*(getSide2()*getSide2())==(getSide1()*getSide1())) {
					return true;
				}else
					return false;
			}
			public void showData() {
				super.showData();
				System.out.println("Area of Triangle is : "+(getSide1()*getSide2()*getSide3()));
				if(isRightAngleTriangle()) {
					System.out.println("Your Entered Triangle is Right angle Triangle");
				}else {
					System.out.println("Your Entered Triangle is regular Triangle");
				}
			}
			
}

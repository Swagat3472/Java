package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Cow extends Animal{
		private int milkInLiters;

		public Cow() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Cow(String name, int age) {
			super(name, age);
			// TODO Auto-generated constructor stub
		}

		public Cow(int milkInLiters) {
			super();
			this.milkInLiters = milkInLiters;
		}

		public int getMilkInLiters() {
			return milkInLiters;
		}

		public void setMilkInLiters(int milkInLiters) {
			this.milkInLiters = milkInLiters;
		}
		public void acceptData(Scanner sc) {
			super.acceptData(sc);
			System.out.print("Enter How many liters milk cow give in day : ");
			this.setMilkInLiters(sc.nextInt());
			
		}
		public void showData() {
			super.showData();
			System.out.println(getName()+" prouduce around "+getMilkInLiters()+" Liters sssssssof milk in day");
		}
}

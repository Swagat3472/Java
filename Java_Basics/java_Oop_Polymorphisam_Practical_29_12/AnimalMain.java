package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class AnimalMain {
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			/*
			Dog dog = new Dog();
			dog.acceptData(sc);
			System.out.println();
			dog.showData();
			System.out.println();
			*/
			
			/*
			Tiger tg =new Tiger();
			tg.acceptData(sc);
			System.out.println();
			tg.showData();
			System.out.println();
			*/
			
			Cow cow =new Cow();
			cow.acceptData(sc);
			System.out.println();
			cow.showData();

			
		}
}

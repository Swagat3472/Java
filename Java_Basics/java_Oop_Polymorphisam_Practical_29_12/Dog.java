package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Dog extends Animal {
		private String Breed;
		private boolean isToiletTrining;
		public Dog() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Dog(String name, int age) {
			super(name, age);
			// TODO Auto-generated constructor stub
		}
		public Dog(String breed, boolean isToiletTrining) {
			super();
			Breed = breed;
			this.isToiletTrining = isToiletTrining;
		}
		public String getBreed() {
			return Breed;
		}
		public void setBreed(String breed) {
			Breed = breed;
		}
		public boolean isToiletTrining() {
			return isToiletTrining;
		}
		public void setToiletTrining(boolean isToiletTrining) {
			this.isToiletTrining = isToiletTrining;
		}
		
		public void acceptData(Scanner sc) {
			super.acceptData(sc);
			System.out.print("Enter Breed of animal : ");
			this.setBreed(sc.next());
			System.out.print("Enter is the Dog have Toilet Trining? (True/Falsa) : ");
			this.setToiletTrining(sc.nextBoolean());
			
		}
		public void showData() {
			super.showData();
			System.out.println(getName()+" is a dog and his breed is : "+getBreed());
			if(isToiletTrining) {
			System.out.println(getName()+" have Toilet Trining.");
			}else{
				System.out.println(getName()+" not have Toilet Trining.");
			}
		}
}







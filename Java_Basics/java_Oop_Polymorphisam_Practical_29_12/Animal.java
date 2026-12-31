package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Animal {
		private String name;
		private int age;
		public Animal() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Animal(String name, int age) {
			super();
			this.name = name;
			this.age = age;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getAge() {
			return age;
		}
		public void setAge(int age) {
			this.age = age;
		}
		
		public void acceptData(Scanner sc) {
			System.out.print("Enter Name of Animal : ");
			this.setName(sc.next());
			System.out.print("Enter age of Animal : ");
			this.setAge(sc.nextInt());
		}
		
		public void showData() {
			System.out.println("Name of Animal is : "+getName());
			System.out.println("Age of Animal is : "+getAge());
			
		}
}

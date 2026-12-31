package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Person {
		private String name;
		private int age;
		public Person() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Person(String name, int age) {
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
			System.out.println("Enter Name : ");
			this.setName(sc.next());
			System.out.println("Enter Your age : ");
			this.setAge(sc.nextInt());
		}
			@Override
			public String toString() {
				return "Person [name=" + name + ", age=" + age + "]";
			}
		
		
}

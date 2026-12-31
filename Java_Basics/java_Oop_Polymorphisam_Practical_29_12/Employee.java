package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Employee extends Person {
		private double salary;
		private int empid;
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Employee(String name, int age) {
			super(name, age);
			// TODO Auto-generated constructor stub
		}
		public Employee(double salary, int empid) {
			super();
			this.salary = salary;
			this.empid = empid;
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public int getEmpid() {
			return empid;
		}
		public void setEmpid(int empid) {
			this.empid = empid;
		}
		
		public void acceptData(Scanner sc) {
		
			super.acceptData(sc);
			System.out.println("Enter Employee Id : ");
			this.setEmpid(sc.nextInt());
			System.out.println("Enter Salary: ");
			this.setSalary(sc.nextDouble());
		}
		@Override
		public String toString() {
			
			return super.toString() +"Employee [salary=" + salary + ", empid=" + empid + "]";
		}
		
}

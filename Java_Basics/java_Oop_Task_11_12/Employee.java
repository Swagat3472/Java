package java_Oop_Task_11_12;

import java.util.Scanner;

public class Employee {
	
		private String name;
		private int age;
		private double salary;
		private int empId;
		
		public Employee() {
			this.name= "Unknown";
			this.age=26;
			this.salary=0.0;
			this.empId=0;
		}
		
		public Employee(int age, double salary,String name,int empId) {
			this.age = age;
			this.empId= empId;
			this.salary=salary;
			this.name=name;
		}
		private static Scanner sc = new Scanner(System.in);
		private static Employee employeeArr[] = new Employee[5];
		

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
			if(age>20&&age<60) {
				this.age = age;
			}else {
				System.out.println("You can not work.");
			}
		}
		public double getSalary() {
			return salary;
		}
		public void setSalary(double salary) {
			this.salary = salary;
		}
		public int getEmpId() {
			return empId;
		}
		public void setEmpId(int empId) {
			this.empId = empId;
		}
		
		public static void enterEmpData() {
			for(int i = 0;i<employeeArr.length;i++) {
				employeeArr[i]=new Employee();
				employeeArr[i].acceptEmpData();
			}
		}
		public static void diaplyEmpData() {
			for(int i= 0;i<employeeArr.length;i++) {
				employeeArr[i].showEmpData();
			}
		}
		public static void sortBySalary() {
			for(int i = 0;i< employeeArr.length; i++) {
				for(int j =i+1; j<employeeArr.length;j++) {
					if(employeeArr[i].getSalary()>employeeArr[j].getSalary()) {
						Employee emp = employeeArr[i];
						employeeArr[i]=employeeArr[j];
						employeeArr[j]=emp;
						
					}
				}
			}
			
		}
		public static void sortByAge() {
			for(int i = 0;i< employeeArr.length; i++) {
				for(int j =i+1; j<employeeArr.length;j++) {
					if(employeeArr[i].getAge()<employeeArr[j].getAge()) {
						Employee emp = employeeArr[i];
						employeeArr[i]=employeeArr[j];
						employeeArr[j]=emp;
						
					}
				}
			}
			
		}
		
		public void acceptEmpData() {
			
			System.out.println("Enter valid Details : ");
			System.out.print("Enter Employee ID : ");
			setEmpId(sc.nextInt());
			
			System.out.print("Enter Employee name : ");
			setName(sc.next());
			
			System.out.print("Enter Employee Age :");
			setAge(sc.nextInt());
			
			System.out.print("Enter Employee Salary :");
			setSalary(sc.nextDouble());
			
		}
		public void showEmpData() {
			System.out.println("Employee Data :");
			System.out.println("Employee ID :"+empId);
			System.out.println("Employee Name :"+name);
			System.out.println("Employee Age :"+age);
			System.out.println("Employee Salary :"+salary);
		}

		@Override
		public String toString() {
			return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + ", empId=" + empId + "]";
		}
		
		
}

















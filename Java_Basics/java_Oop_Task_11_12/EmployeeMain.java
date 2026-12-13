package java_Oop_Task_11_12;

import java.util.Scanner;

public class EmployeeMain {
		public static void main(String[] args) {
			Employee ep = new Employee()	;
			Scanner sc = new Scanner(System.in);
			Employee.enterEmpData();
			System.out.println();
			Employee.diaplyEmpData();
			System.out.println();
			Employee.sortByAge();
			Employee.diaplyEmpData();
			System.out.println();
			Employee.sortBySalary();
			Employee.diaplyEmpData();
			
		}
}

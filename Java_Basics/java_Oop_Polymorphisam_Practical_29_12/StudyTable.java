package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class StudyTable extends Table {
		private String sub;

		public StudyTable() {
			super();
			// TODO Auto-generated constructor stub
		}

		public StudyTable(String type, double price) {
			super(type, price);
			// TODO Auto-generated constructor stub
		}

		public StudyTable(String sub) {
			super();
			this.sub = sub;
		}

		public String getSub() {
			return sub;
		}

		public void setSub(String sub) {
			this.sub = sub;
		}
		
		public void acceptData(Scanner sc) {
			super.acceptData(sc);
			System.out.println("Enter Food Name : ");
			this.setSub(sc.next());
		}

		@Override
		public String toString() {
			return super.toString() + "StudyTable [sub=" + sub + "]";
		}
		
}

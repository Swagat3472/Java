package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class OfficeTable extends Table {
		private String setup;

		public OfficeTable() {
			super();
			// TODO Auto-generated constructor stub
		}

		public OfficeTable(String type, double price) {
			super(type, price);
			// TODO Auto-generated constructor stub
		}

		public OfficeTable(String setup) {
			super();
			this.setup = setup;
		}

		public String getSetup() {
			return setup;
		}

		public void setSetup(String setup) {
			this.setup = setup;
		}
		
		public void acceptData(Scanner sc) {
			super.acceptData(sc);
			System.out.println("Enter Food Name : ");
			this.setSetup(sc.next());
			
		}

		@Override
		public String toString() {
			return super.toString() + "OfficeTable [setup=" + setup + "]";
		}
		
}

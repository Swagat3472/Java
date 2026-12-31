package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class Tiger extends Animal {
			private String fevanimal;
			private int stripsOnBack;
			public Tiger() {
				super();
				// TODO Auto-generated constructor stub
			}
			
			public Tiger(String name, int age, String fevanimal, int stripsOnBack) {
				super(name, age);
				this.fevanimal = fevanimal;
				this.stripsOnBack = stripsOnBack;
			}

			public String getFevanimal() {
				return fevanimal;
			}
			public void setFevanimal(String fevanimal) {
				this.fevanimal = fevanimal;
			}
			public int getStripsOnBack() {
				return stripsOnBack;
			}
			public void setStripsOnBack(int stripsOnBack) {
				this.stripsOnBack = stripsOnBack;
			}
			public void acceptData(Scanner sc) {
				super.acceptData(sc);
				System.out.print("Enter Favourite animal of "+getName()+" : ");
				this.setFevanimal(sc.next());
				System.out.print("Enter Enter How many strips"+getName()+"have : ");
				this.setStripsOnBack(sc.nextInt());
			}
			public void showData() {
				super.showData();
				System.out.println("Favourite animal of "+getName()+" is "+getFevanimal());
				System.out.println(getName()+" has total "+getStripsOnBack()+" on his back");
			}	
}




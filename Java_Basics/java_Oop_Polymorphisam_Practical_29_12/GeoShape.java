package java_Oop_Polymorphisam_Practical_29_12;

import java.util.Scanner;

public class GeoShape {
	 	private String color;
	    private boolean filled;
		public GeoShape() {
			super();
			// TODO Auto-generated constructor stub
		}
		public GeoShape(String color, boolean filled) {
			super();
			this.color = color;
			this.filled = filled;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
		public boolean isFilled() {
			return filled;
		}
		public void setFilled(boolean filled) {
			this.filled = filled;
		} 
		public void acceptData(Scanner sc) {
			System.out.print("Enter Color of shape : ");
			this.setColor(sc.next());
			System.out.print("Enter is the shap is filld or not? (true/false) : ");
			this.setFilled(sc.nextBoolean());
			
		}
		public void showData() {
			System.out.println("Shap color is "+getColor());
			if(isFilled()) {
				System.out.println("Shape is filled");
			}else {
				System.out.println("Shape is not filled");
			}
		}	
}

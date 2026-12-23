package java_Oop_Has_a_Realtionship_22_12;


public class mainClass {
		public static void main(String[] args) {
			Bricks bricks = new Bricks("Red Soil");
			Lift lift = new Lift(1000,500.45);
			
			Building building = new Building(bricks,lift);
			System.out.println(building);
			System.out.println();
			Bricks bricks2 = new Bricks();
			bricks2.setBrickName("cement");
			Lift lift2 = new Lift();
			lift2.setLoadCapacity(1000.45);
			lift2.setPowerConsumpution(300);
			System.out.println(bricks2);
			System.out.println(lift2);
			
			Login login = new Login(1,"sai");
			
			Laptop laptop = new Laptop("Lenov",577687.07,"Development");
			
			Employee emp = new Employee(login,laptop);
			
			System.out.println(emp);
			System.out.println();
			Login login2 = new Login();
			login2.setId(2);
			login2.setName("Yogesh");
			Employee emp2 = new Employee();
			emp2.setLogin(login2);
			System.out.println(login2);	
		}
}

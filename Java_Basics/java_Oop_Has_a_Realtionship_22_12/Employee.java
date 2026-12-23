package java_Oop_Has_a_Realtionship_22_12;

public class Employee {
		private Login login;
		private Laptop laptop;
		
		public Employee(Login login, Laptop laptop) {
			super();
			this.login = login;
			this.laptop = laptop;
		}
		public Employee() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Laptop getLaptop() {
			return laptop;
		}
		public void setLaptop(Laptop laptop) {
			this.laptop = laptop;
		}
		public Login getLogin() {
			return login;
		}
		public void setLogin(Login login) {
			this.login = login;
		}
		@Override
		public String toString() {
			return "Employee [login=" + login + ", laptop=" + laptop + "]";
		}
}

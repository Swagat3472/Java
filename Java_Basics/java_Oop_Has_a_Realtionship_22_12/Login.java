package java_Oop_Has_a_Realtionship_22_12;

public class Login {
		private int id;
		private String name;

		public Login(int id, String name) {
			super();
			this.id = id;
			this.name = name;
		}
		public Login() {
			super();
			// TODO Auto-generated constructor stub
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		@Override
		public String toString() {
			return "Login [id=" + id + ", name=" + name + "]";
		}
}

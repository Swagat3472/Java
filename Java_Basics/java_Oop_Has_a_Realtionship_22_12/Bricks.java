package java_Oop_Has_a_Realtionship_22_12;

public class Bricks {
		private String brickName;
		
		public Bricks() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Bricks(String brickName) {
			super();
			this.brickName = brickName;
		}
		public String getBrickName() {
			return brickName;
		}

		public void setBrickName(String brickName) {
			this.brickName = brickName;
		}
		@Override
		public String toString() {
			return "Bricks [brickName=" + brickName + "]";
		}
		 
}

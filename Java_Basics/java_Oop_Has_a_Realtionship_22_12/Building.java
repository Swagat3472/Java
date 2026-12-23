package java_Oop_Has_a_Realtionship_22_12;

public class Building {
		private Bricks bricks;
		private Lift lift;
		
		
		
		public Lift getLift() {
			return lift;
		}

		public void setLift(Lift lift) {
			this.lift = lift;
		}

		public Building(Bricks bricks, Lift lift) {
			super();
			this.bricks = bricks;
			this.lift = lift;
		}

		public Building() {
			super();
		}

		public Building(Bricks bricks) {
			super();
			this.bricks = bricks;
		}

		public Bricks getBricks() {
			return bricks;
		}

		public void setBricks(Bricks bricks) {
			this.bricks = bricks;
		}

		@Override
		public String toString() {
			return "Building [bricks=" + bricks + ", lift=" + lift + "]";
		}
		
		
		
}

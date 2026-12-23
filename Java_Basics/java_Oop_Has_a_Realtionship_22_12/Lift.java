package java_Oop_Has_a_Realtionship_22_12;

public class Lift {
		private int PowerConsumpution;
		private double LoadCapacity;
		public Lift() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Lift(int powerConsumpution, double loadCapacity) {
			super();
			PowerConsumpution = powerConsumpution;
			LoadCapacity = loadCapacity;
		}
		public int getPowerConsumpution() {
			return PowerConsumpution;
		}
		public void setPowerConsumpution(int powerConsumpution) {
			PowerConsumpution = powerConsumpution;
		}
		public double getLoadCapacity() {
			return LoadCapacity;
		}
		public void setLoadCapacity(double loadCapacity) {
			LoadCapacity = loadCapacity;
		}
		@Override
		public String toString() {
			return "Lift [PowerConsumpution=" + PowerConsumpution + ", LoadCapacity=" + LoadCapacity + "]";
		}
		
		
}

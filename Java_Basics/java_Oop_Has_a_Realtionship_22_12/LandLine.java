package java_Oop_Has_a_Realtionship_22_12;

public class LandLine extends Phone {
		private double wireLength;
		private String dialTone;
		private String num;
		public LandLine() {
			super();
			// TODO Auto-generated constructor stub
		}
		public LandLine(String brandName, double price, double modelNumber) {
			super(brandName, price, modelNumber);
			// TODO Auto-generated constructor stub
		}
		public LandLine(double wireLength, String dialTone) {
			super();
			this.wireLength = wireLength;
			this.dialTone = dialTone;
		}
		
		public LandLine(String num) {
			super();
			this.num = num;
		}
		public double getWireLength() {
			return wireLength;
		}
		public void setWireLength(double wireLength) {
			this.wireLength = wireLength;
		}
		public void setDialTone(String dialTone) {
			this.dialTone = dialTone;
		}
		public String getDialTone() {
			return dialTone;
		}
		public void setNum(String num) {
			this.num = num;
		}	
		public void dialNumber() {
			System.out.println("Dialing "+num+" via "+dialTone+" tone");
		}
		@Override
		public String toString() {
			return "LandLine [wireLength=" + wireLength + ", dialTone=" + dialTone + ", toString()=" + super.toString()
					+ "]";
		}		
}

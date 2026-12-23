package java_Oop_Has_a_Realtionship_22_12;

public class CellPhone extends Phone {
		
		private double batteryCapacity;
		private String sms;

		public CellPhone() {
			super();
			// TODO Auto-generated constructor stub
		}
		public CellPhone(String brandName, double price, double modelNumber) {
			super(brandName, price, modelNumber);
			// TODO Auto-generated constructor stub
		}
		public double getBatteryCapacity() {
			return batteryCapacity;
		}
		public void setBatteryCapacity(double batteryCapacity) {
			this.batteryCapacity = batteryCapacity;
		}
		public String getSms() {
			return sms;
		}
		public void setSms(String sms) {
			this.sms = sms;
		}
		public CellPhone(double batteryCapacity, String sms) {
			super();
			this.batteryCapacity = batteryCapacity;
			this.sms = sms;
		}
		public String sendSms() {
			if(sms!=null) {
				return "Sending SMS : "+sms;
			}else {
				return "NO messege to send.";
			}
		}
		@Override
		public String toString() {
			return "CellPhone [batteryCapacity=" + batteryCapacity + ", toString()=" + super.toString() + "]";
		}
}

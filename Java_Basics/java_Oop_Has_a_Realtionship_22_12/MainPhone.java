package java_Oop_Has_a_Realtionship_22_12;

public class MainPhone {
		public static void main(String[] args) {
			CellPhone cellphone = new CellPhone();
			cellphone.setBrandName("Huawe");
			cellphone.setModelNumber(911.33);
			cellphone.setPrice(9999.99);
			cellphone.setBatteryCapacity(15000);
			cellphone.setSms("Every thing is fine...");
			System.out.println(cellphone);
			cellphone.makeCall();
			System.out.println(cellphone.sendSms());
			System.out.println();
			
			SmartPhone smartphone = new SmartPhone();
			smartphone.setBrandName("Vivo");
			smartphone.setModelNumber(2.01);
			smartphone.setPrice(76500.0);
			smartphone.setBrowser("FireFox");
			smartphone.setOs("Android");
			System.out.println(smartphone);
			smartphone.makeCall();
			smartphone.browserInternet();
			System.out.println();
			
			LandLine landline = new LandLine();
			landline.setBrandName("Jio");
			landline.setModelNumber(6.1);
			landline.setPrice(200.56);
			landline.setNum("9847537453");
			landline.setWireLength(10);
			landline.setDialTone("Houny buny");
			System.out.println(landline);
			landline.dialNumber();
			
		}
}

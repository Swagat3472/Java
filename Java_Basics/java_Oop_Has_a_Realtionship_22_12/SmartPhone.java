package java_Oop_Has_a_Realtionship_22_12;

public class SmartPhone extends Phone {
			private String os;
			private String browser;
			public SmartPhone() {
				super();
				// TODO Auto-generated constructor stub
			}
			public SmartPhone(String brandName, double price, double modelNumber) {
				super(brandName, price, modelNumber);
				// TODO Auto-generated constructor stub
			}
			public SmartPhone(String os, String browser) {
				super();
				this.os = os;
				this.browser = browser;
			}
			public String getOs() {
				return os;
			}
			public void setOs(String os) {
				this.os = os;
			}
			public String getBrowser() {
				return browser;
			}
			public void setBrowser(String browser) {
				this.browser = browser;
			}
			public void browserInternet() {
				System.out.println("Browsing Internet in "+browser+" browser");
			}
			@Override
			public String toString() {
				return "SmartPhone [os=" + os + ", toString()=" + super.toString() + "]";
			}
}

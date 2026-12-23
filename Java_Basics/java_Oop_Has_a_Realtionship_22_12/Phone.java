package java_Oop_Has_a_Realtionship_22_12;

public class Phone {
		private String brandName;
		private double price;
		private double modelNumber;
		public Phone() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Phone(String brandName, double price, double modelNumber) {
			super();
			this.brandName = brandName;
			this.price = price;
			this.modelNumber = modelNumber;
		}
		public String getBrandName() {
			return brandName;
		}
		public void setBrandName(String brandName) {
			this.brandName = brandName;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public double getModelNumber() {
			return modelNumber;
		}
		public void setModelNumber(double modelNumber) {
			this.modelNumber = modelNumber;
		}
		public void makeCall() {
			System.out.println("Calling from "+brandName+" ("+modelNumber+")");
		}
		@Override
		public String toString() {
			return "Phone [brandName=" + brandName + ", price=" + price + ", modelNumber=" + modelNumber + "]";
		}
			
		
}

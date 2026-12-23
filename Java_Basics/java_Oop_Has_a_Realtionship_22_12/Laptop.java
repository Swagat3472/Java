package java_Oop_Has_a_Realtionship_22_12;

public class Laptop {
		private String brandName;
		private double priceOfLaptop;
		private String useCase;
		public Laptop() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Laptop(String brandName, double priceOfLaptop, String useCase) {
			super();
			this.brandName = brandName;
			this.priceOfLaptop = priceOfLaptop;
			this.useCase = useCase;
		}
		public String getBrandName() {
			return brandName;
		}
		public void setBrandName(String brandName) {
			this.brandName = brandName;
		}
		public double getPriceOfLaptop() {
			return priceOfLaptop;
		}
		public void setPriceOfLaptop(double priceOfLaptop) {
			this.priceOfLaptop = priceOfLaptop;
		}
		public String getUseCase() {
			return useCase;
		}
		public void setUseCase(String useCase) {
			this.useCase = useCase;
		}
		@Override
		public String toString() {
			return "Laptop [brandName=" + brandName + ", priceOfLaptop=" + priceOfLaptop + ", useCase=" + useCase + "]";
		}
		
		
		
		
		
}

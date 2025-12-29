//inherit from Product == Child Class
public class Food extends Product {

	private int calorie;
	
	public Food(String name, int price, int calorie) {
		super(name, price);
		
		this.calorie = calorie;
	}
	
	@Override
	public String getInfo() {
		return super.getInfo() + ", calorie: " + this.calorie + "kcal (Food)";
	}
	
	public int getCalorie() {
		return this.calorie;
	}
	
}

//inherit from Product == Child Class
public class Drink extends Product{

	private int volume_ml;
	
	public Drink(String name, int price, int volume_ml) {
		
		super(name, price);
		
		this.volume_ml = volume_ml;
	}
	
	@Override
	public String getInfo() {
		return super.getInfo() + ", volume: " + this.volume_ml + "ml (Drink)";
	}
	
	public int getVolume() {
		return this.volume_ml;
	}
}

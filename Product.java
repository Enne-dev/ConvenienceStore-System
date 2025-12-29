/*Parent Class*/

public abstract class Product {
	
	//Child -> Parent : protected
	protected String name;
	protected int price;
	
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}
	
	
	//Getter Method
	public String getName() {
		return name;
	}
	
	public int getPrice() {
		return price;
	}
	
	public String getInfo() {
		return "name: " + name + ", price: " + price + "Won";
	}
}

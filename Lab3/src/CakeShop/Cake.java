package CakeShop;

// Student Name: Heath McLaughlin
// LSU ID: 896284248
// Assignment: Lab 3

public class Cake implements Comparable<Cake>{
	// Instance variables
	private int tiers;
	private String flavor;
	private double price;

	private void setTiers(int t) {
		this.tiers = t;
	}
	private void setFlavor(String f) {
		this.flavor = f;
	}
	public void setPrice(double p){
		price = p;
	}
	
	public Cake(int tiers, String flavor, double price) {
		this.setTiers(tiers);
		this.setFlavor(flavor);
		this.setPrice(price);
	}

	public int getTiers() {
		return tiers;
	}
	
	public String getFlavor() {
		return flavor;
	}
	
	public double getPrice() {
		return price;
	}
	

	public void printCard(){
		System.out.printf("A %d tier %s cake \t\t $%.2f\n", tiers, flavor, price);
	}

	@Override
	public int compareTo(Cake c) {
		int flavorCompare = this.flavor.compareTo(c.flavor);
		
		if (flavorCompare != 0) {
			return flavorCompare;
		}
		return Double.compare(this.price, c.price);
	}

}

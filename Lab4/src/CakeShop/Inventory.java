package CakeShop;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;

public class Inventory {
	private ArrayList<Cake> cakes;

	public Inventory(){
		cakes = new ArrayList<>();
	}

	public void addCake(Cake c){
		cakes.add(c);
	}

	public void listInventory(){
		Collections.sort(cakes);
		for(Cake cake : cakes){
			cake.printCard();
		}
	}


	
	public void priceChange(double percent){
		
		for(Cake cake : cakes) {
			cake.setPrice(percent * cake.getPrice());
		}

	}

	public void saveInventory() throws FileNotFoundException{
		
		PrintWriter outFile = new PrintWriter("inventory.csv");
		for(Cake cake : cakes) {
			outFile.printf("%n%d,%s,%.2f", cake.getTiers(), cake.getFlavor(), cake.getPrice());
		}
		outFile.close();
	}
}

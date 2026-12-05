package CakeShop;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CakeRunner {
	public static void main(String[] args) throws FileNotFoundException{
		Inventory cakes = populate();

		char option = 'a';
		Scanner in = new Scanner(System.in);
		while(option != 'q'){
			menuList();

			option = in.next().charAt(0);
			switch(option){
				case '1':
					promptAddCake(cakes);
					break;
				case '2':
					cakes.listInventory();
					break;
				case '3':
					promptChangePrice(cakes);
					break;
			}
		}

		cakes.saveInventory();
		in.close();
	}

	public static void menuList(){
		System.out.println("Please select one of the following:");
		System.out.println("\t1- Make a new cake");
		System.out.println("\t2- List Inventory");
		System.out.println("\t3- Change Price");
		System.out.println("\tq- Exit");
	}

	public static Inventory populate() throws FileNotFoundException{
		Inventory cakes = new Inventory();
		
		File inFile;
		Scanner in;
		
		try {
			inFile = new File("/Users/heathmclaughlin/Downloads/Lab4/inventory.csv");
			in = new Scanner(inFile);
		}
		catch (FileNotFoundException e) {
			inFile = new File("/Users/heathmclaughlin/Downloads/Lab4/src/CakeShop/cakes.csv");
			in = new Scanner(inFile);
		}
		
		if(in.hasNextLine()) {
		in.nextLine();
		}

		while(in.hasNextLine()){
			String line = in.nextLine();
			String[] values = line.split(",");

			cakes.addCake(new Cake(Integer.parseInt(values[0]), values[1], Double.parseDouble(values[2])));
		}

		in.close();
		return cakes;
	}

	public static void promptAddCake(Inventory i){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("How many tiers is this cake?");
		int t = input.nextInt();
		
		System.out.println("What is the flavor of your cake?");
		String f = input.next();
		
		System.out.println("How much is this cake?");
		double p = input.nextDouble();
		
		i.addCake(new Cake(t, f, p));
		

	}

	public static void promptChangePrice(Inventory i){
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter percent price change: ");
		double percent = Double.parseDouble(input.nextLine());
		
		i.priceChange(percent);
	}

}

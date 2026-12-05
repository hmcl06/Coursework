package Bookstore;

//Student Name: Heath McLaughlin
//LSU ID: 896284248
//Assignment: Lab 5

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import Bookstore.Enums.PublicationTypes;
import Bookstore.Publications.Book;
import Bookstore.Publications.Magazine;
import Bookstore.Publications.Publication;
import Bookstore.Publications.Research;

public class BookstoreRunner {
	public static void main(String[] args) throws FileNotFoundException{
		Inventory bookStore = populatePublications();

		bookStore.listInventory();
	}

	public static Inventory populatePublications() throws FileNotFoundException{
		Inventory i = new Inventory();
		File infile = new File("./Data/items.tsv");
		Scanner input = new Scanner(infile);

		while(input.hasNextLine()){
			String productInfo = input.nextLine();
			if(!productInfo.isBlank()){
				i.addPublication(publicationFactory(productInfo));
			}
		}

		return i;
	}

	public static Publication publicationFactory(String dataString){
		Publication p = null;
		String[] data = dataString.split("\t");

		switch(PublicationTypes.valueOf(data[0].toUpperCase())){

		case BOOK:
			   p = new Book(
			       data[1],                 // title
			       data[2],                 // genre
			       data[3],                 // author
			       data[4],                 // publisher
			       Integer.parseInt(data[5]) // year
			   );
			   break;
		case MAGAZINE:
			   p = new Magazine(
			       data[1],                 // title
			       data[2],                 // genre
			       Integer.parseInt(data[3]),// issue
			       Integer.parseInt(data[4]),// volume
			       data[5]					// publisher
			   );
			   break;
		case PUBLICATION:
			   p = new Publication(
			       data[1],                 // title
			       data[2]          	    // genre
			   );
			   break;
		case RESEARCH:
			   p = new Research(
			       data[1],                 // title
			       data[2],                 // genre
			       data[3].split(","),      // author
			       data[4],                 // publisher
			       Integer.parseInt(data[5]) // year
			   );
			   break;
		}

		return p;
	}

}

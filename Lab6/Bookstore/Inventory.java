package Bookstore;

import java.util.ArrayList;
import java.util.Collections;

import Bookstore.Interfaces.Citable;
import Bookstore.Publications.Publication;

public class Inventory {
	private ArrayList<Publication> publications;

	public Inventory(){
		publications = new ArrayList<>();
	}

	public void addPublication(Publication p){
		publications.add(p);
	}

	public void listInventory(){
		Collections.sort(publications);
		for(Publication pub: publications){
			pub.printInfo();
		}
	}

	public void printBibliography(){
		for(Publication pub: publications) {
			if(pub instanceof Citable) {
				((Citable)pub).MLACitation();
			}
		}
	}
}

package Bookstore.Publications;

import Bookstore.Interfaces.Citable;

public class Research extends Publication implements Citable{
	private String[] authors;
	private String journal;
	private int publicationYear;

	public Research(String t, String g, String[] a, String j, int pY){
		super(t, g);
		authors = a;
		journal = j;
		publicationYear = pY;
	}

	@Override
	public void printInfo() {
		String authorString = authors[0];
		if(authors.length > 1){
			authorString += " et al.";
		}

		System.out.printf("%s by %s was published in %s in %d :: %s%n", title, authorString, journal, publicationYear, genre);
	}

	public void MLACitation() {
		String authorString = authors[0];
		if(authors.length > 1){
			authorString += " et al.";
		}
		
		System.out.printf("%s. %s. %s, %d.%n", authorString, title, journal, publicationYear);
	}
}

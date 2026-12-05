package Bookstore.Publications;

import Bookstore.Interfaces.Citable;

public class Book extends Publication implements Citable{
	private String author;
	private String publisher;
	private int publicationYear;

	public Book(String t, String g, String a, String p, int pY){
		super(t, g);
		author = a;
		publisher = p;
		publicationYear = pY;
	}

	@Override
	public void printInfo() {
		System.out.printf("%s by %s was published by %s in %d :: %s%n", title, author, publisher, publicationYear, genre);
	}

	public void MLACitation() {
		System.out.printf("%s. %s. %s, %d.%n", author, title, publisher, publicationYear);
	}
}

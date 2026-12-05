package Bookstore.Publications;

import Bookstore.Interfaces.Citable;

public class Magazine extends Publication implements Citable{
	private int issue;
	private int volume;
	private String publisher;

	public Magazine(String t, String g, int i, int v, String p){
		super(t, g);
		issue = i;
		volume = v;
		publisher = p;
	}

	@Override
	public void printInfo() {
		System.out.printf("%s was published by %s in Volume %d issue %d :: %s%n", title, publisher, volume, issue, genre);
	}

	public void MLACitation() {
		System.out.printf("%s. %s. %d, %d.%n", title, publisher, volume, issue);
	}
}

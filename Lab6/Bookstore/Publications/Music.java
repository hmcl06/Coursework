package Bookstore.Publications;

import Bookstore.Interfaces.Citable;

public class Music extends Publication implements Citable{
	private String artist;
	private String lengthType;

	public Music(String t, String g, String a, String lT){
		super(t, g);
		artist = a;
		lengthType = lT;
	}

	@Override
	public void printInfo(){
		System.out.printf("%s is a %s by %s :: %s", title, lengthType, artist, genre);
	}

	public void MLACitation() {
		System.out.printf("%s. %s. %s.%n", artist, title, lengthType);
	}
}

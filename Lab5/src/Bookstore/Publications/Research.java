package Bookstore.Publications;

public class Research extends Publication{
	private String[] authors;
	private String journal;
	private int publicationYear;

	public Research(String title, String genre, String[] authors, String journal, int publicationYear) {
		super(title, genre);
		this.authors = authors;
		this.journal = journal;
		this.publicationYear = publicationYear;
	}

	@Override
	public void printInfo() {
		String author;
		if(authors != null && authors.length > 1) {
			author = authors[0] + " et al.";
		}
		else if(authors != null && authors.length == 1) {
			author = authors[0];
		}
		else {
			author = "Unkown";
		}
		System.out.printf("%s by %s was published in %s in %d :: %s%n", title, author, journal, publicationYear, genre);
		
		
	}
}

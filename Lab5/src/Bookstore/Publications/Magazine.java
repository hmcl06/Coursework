package Bookstore.Publications;

public class Magazine extends Publication{
	private int issue;
	private int volume;
	private String publisher;

	public Magazine(String title, String genre, int issue, int volume, String publisher) {
		super(title, genre);
		this.issue = issue;
		this.publisher = publisher;
		this.volume = volume;
	}
	@Override
	public void printInfo() {
		System.out.printf("%s was published by %s in %d %d :: %s%n", title, publisher, volume, issue, genre);
	}
}

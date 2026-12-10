package constructor09_12_2026;

import java.util.Scanner;

public class Book {
	private String title;
	private String author;
	private double price;
	
	private static Scanner sc = new Scanner(System.in);
	
	public Book(String title,String author) {
		setTitle(title);
		setAuthor(author);
		displayBookData();
	}
	public Book(String title,String author,double price) {
		setTitle(title);
		setAuthor(author);
		setPrice(price);
		displayBookData();
	}
	public Book() {
		acceptBookData();
		displayBookData();
	}

	public void setTitle(String t) {
		title = t;
	}

	public String getTitle() {
		return title;
	}

	public void setAuthor(String a) {
		author = a;
	}

	public String getAuthor() {
		return author;
	}

	public void setPrice(double p) {
		price = p;
	}

	public double getPrice() {
		return price;
	}

	public void acceptBookData() {
		System.out.println("Enter Book Title- ");
		setTitle(sc.next());
		System.out.println("Enter Author Name- ");
		setAuthor(sc.next());
		System.out.println("Enter Book Price- ");
		setPrice(sc.nextDouble());
	}

	public void displayBookData() {
		System.out.println("Book Title- " + getTitle());
		System.out.println("Author Name- " + getAuthor());
		System.out.println("Book Price- " + getPrice());
	}

}

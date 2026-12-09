package constructor08_11_2026;

import java.util.Scanner;

public class Book {
	private String name;
	private int quantity;
	private double price;
	private String genre;
	
	public Book() {
		acceptBookData();
		displayBookData();
	}
	
	public Book(String name,int quantity,double price,String genre) {
		setName(name);
		setQuantity(quantity);
		setPrice(price);
		setGenre(genre);
		displayBookData();
	}
	
	public void setName(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	public void setQuantity(int q) {
		quantity=q;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setPrice(double p) {
		price=p;
	}
	public double getPrice() {
		return price;
	}
	public void setGenre(String g) {
		genre=g;
	}
	public String getGenre() {
		return genre;
	}
	
	public void acceptBookData() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter book name: ");
		setName(sc.next());
		System.out.println("Enter book quantity: ");
		setQuantity(sc.nextInt());
		System.out.println("Enter book price: ");
		setPrice(sc.nextDouble());
		System.out.println("Enter book genre: ");
		setGenre(sc.next());	
	}
	
	public void displayBookData() {
		System.out.println("------Book Details-----");
		System.out.println("Book Name- "+getName());
		System.out.println("Quantity- "+getQuantity());
		System.out.println("Price- "+getPrice());
		System.out.println("Book Genre- "+getGenre());
	}

}

package librarybookmanagement281;

public class book {
	package model;

	public class Book extends LibraryItem {
	    private String bookId;
	    private String author;
	    private double price;

	    public Book(String bookId, String title, String author, String publisher, double price) {
	        super(title, publisher);
	        this.bookId = bookId;
	        this.author = author;
	        this.price = price;
	    }

	    public String getBookId() {
	        return bookId;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setAuthor(String author) {
	        this.author = author;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    @Override
	    public void displayDetails() {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Title: " + getTitle());
	        System.out.println("Author: " + author);
	        System.out.println("Publisher: " + getPublisher());
	        System.out.println("Price: " + price);
	    }
	}
}

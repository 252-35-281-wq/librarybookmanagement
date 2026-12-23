package librarybookmanagement281;

public class libraryitem extends mode {
	package model;

	public abstract class LibraryItem {
	    private String title;
	    private String publisher;

	    public LibraryItem(String title, String publisher) {
	        this.title = title;
	        this.publisher = publisher;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public String getPublisher() {
	        return publisher;
	    }

	    public void setTitle(String title) {
	        this.title = title;
	    }

	    public void setPublisher(String publisher) {
	        this.publisher = publisher;
	    }

	    public abstract void displayDetails();
	}
}

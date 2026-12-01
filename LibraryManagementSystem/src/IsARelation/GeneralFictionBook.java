package IsARelation;

import Book.Book;

public class GeneralFictionBook extends Book {
	
	 private String genre;

	    public GeneralFictionBook(String isbn, double price, String genre) {
	        super(isbn, price);
	        this.genre = genre;
	    }

	    public String getGenre() {
	        return genre;
	    }

	    public void setGenre(String genre) {
	        this.genre = genre;
	    }

	    @Override
	    public double calculateFine(int days) {
	        return days * getPricePerDay();
	    }

	    @Override
	    public String toString() {
	        return "GeneralFiction{" +
	                super.toString() +
	                ", Genre: " + genre +
	                '}';
	    }

}

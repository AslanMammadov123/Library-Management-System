package Book;

public class Book {
	 private String ISBN;
	    private boolean isAvailable;
	    private double pricePerDay;

	    protected static int totalBooksCreated = 0;

	    public Book(String isbn, double price) {
	        this.ISBN = isbn;
	        this.pricePerDay = price;
	        this.isAvailable = true;
	        totalBooksCreated++;
	    }

	    public String getISBN() {
	        return ISBN;
	    }

	    public void setISBN(String ISBN) {
	        this.ISBN = ISBN;
	    }

	    public boolean isAvailable() {
	        return isAvailable;
	    }

	    public void setAvailable(boolean available) {
	        isAvailable = available;
	    }

	    public double getPricePerDay() {
	        return pricePerDay;
	    }

	    public void setPricePerDay(double pricePerDay) {
	        this.pricePerDay = pricePerDay;
	    }

	    public double calculateFine(int days) {
	        return days * pricePerDay;
	    }

	    public static int getTotalBooks() {
	        return totalBooksCreated;
	    }

	    @Override
	    public String toString() {
	        return "ISBN: " + ISBN +
	                ", Available: " + isAvailable +
	                ", Price Per Day: " + pricePerDay;
	    }
}

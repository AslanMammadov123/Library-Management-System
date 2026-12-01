package IsARelation;
import Book.Book;

public class ResearchBook extends Book {
	private boolean hasHandlingFee;
    private double serviceFee;

    public ResearchBook(String isbn, double price, double fee) {
        super(isbn, price);
        this.serviceFee = fee;
        this.hasHandlingFee = fee > 0;
    }

    public boolean isHasHandlingFee() {
        return hasHandlingFee;
    }

    public void setHasHandlingFee(boolean hasHandlingFee) {
        this.hasHandlingFee = hasHandlingFee;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(double serviceFee) {
        this.serviceFee = serviceFee;
        this.hasHandlingFee = serviceFee > 0;
    }

    @Override
    public double calculateFine(int days) {
        double fine = days * getPricePerDay();

        if (hasHandlingFee) {
            fine += serviceFee;
        }

        return fine;
    }

    @Override
    public String toString() {
        return "ResearchBook{" +
                super.toString() +
                ", Handling Fee: " + hasHandlingFee +
                ", Service Fee: " + serviceFee +
                '}';
    }

}

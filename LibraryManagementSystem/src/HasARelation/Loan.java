package HasARelation;

import Book.Book;
public class Loan {

	private int loanID;
    private Member member;
    private Book book;
    private String borrowDate;
    private String dueDate;
    private String status;
    private int lateDays;

    public Loan() {
        this.loanID = 0;
        this.member = null;
        this.book = null;
        this.borrowDate = "Unknown";
        this.dueDate = "Unknown";
        this.status = "Active";
        this.lateDays = 0;
    }

    public Loan(int loanID, Member member, Book book, String borrowDate, String dueDate, int lateDays) {
        this.loanID = loanID;
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.status = "Active";
        this.lateDays = lateDays;

        if (book != null) {
            book.setAvailable(false);
        }
    }

    public int getLoanID() {
        return loanID;
    }

    public void setLoanID(int loanID) {
        this.loanID = loanID;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(String borrowDate) {
        this.borrowDate = borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public int getLateDays() {
        return lateDays;
    }

    public void setLateDays(int lateDays) {
        this.lateDays = lateDays;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;

        if (newStatus.equalsIgnoreCase("Returned") && book != null) {
            book.setAvailable(true);
        }
    }

    public double calculateFinalFine() {
        if (book == null) {
            return 0;
        }

        return book.calculateFine(lateDays);
    }

    @Override
    public String toString() {
        return "Loan ID: " + loanID +
                "\nMember: " + member +
                "\nBook: " + book +
                "\nBorrow Date: " + borrowDate +
                "\nDue Date: " + dueDate +
                "\nStatus: " + status +
                "\nLate Days: " + lateDays +
                "\nFinal Fine: " + calculateFinalFine();
    }
}

package LibrarySystemClass;

import java.util.ArrayList;
import Book.Book;
import java.util.HashSet;
import HasARelation.Loan;
import HasARelation.Member;

public class LibrarySystem {

	private static ArrayList<Loan> loanList;
    private static ArrayList<Member> memberList;
    private static ArrayList<Book> bookList;

    private static HashSet<String> isbnSet;

    public LibrarySystem() {
        loanList = new ArrayList<>();
        memberList = new ArrayList<>();
        bookList = new ArrayList<>();
        isbnSet = new HashSet<>();
    }

    public static boolean addBook(Book b) {
        if (isbnSet.contains(b.getISBN())) {
            return false;
        }

        bookList.add(b);
        isbnSet.add(b.getISBN());
        return true;
    }

    public static void addMember(Member m) {
        memberList.add(m);
    }

    public static void addLoan(Loan l) {
        loanList.add(l);
    }

    public static Member searchMemberByID(String id) {
        for (Member m : memberList) {
            if (m.getMemberID().equalsIgnoreCase(id)) {
                return m;
            }
        }

        return null;
    }

    public static Book searchBookByISBN(String isbn) {
        for (Book b : bookList) {
            if (b.getISBN().equalsIgnoreCase(isbn)) {
                return b;
            }
        }

        return null;
    }

    public static Loan searchLoanByID(int loanID) {
        for (Loan l : loanList) {
            if (l.getLoanID() == loanID) {
                return l;
            }
        }

        return null;
    }

    public static boolean deleteLoan(int loanID) {
        for (int i = 0; i < loanList.size(); i++) {
            if (loanList.get(i).getLoanID() == loanID) {
                loanList.remove(i);
                return true;
            }
        }

        return false;
    }

    public static  boolean deleteBook(String isbn) {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).getISBN().equalsIgnoreCase(isbn)) {
                bookList.remove(i);
                isbnSet.remove(isbn);
                return true;
            }
        }

        return false;
    }

    public static boolean deleteMember(String memberID) {
        for (int i = 0; i < memberList.size(); i++) {
            if (memberList.get(i).getMemberID().equalsIgnoreCase(memberID)) {
                memberList.remove(i);
                return true;
            }
        }

        return false;
    }

    public static double calculateTotalRevenue() {
        double total = 0;

        for (Loan l : loanList) {
            total += l.calculateFinalFine();
        }

        return total;
    }

    public static void displayBooks() {
        System.out.println("===== BOOKS =====");

        if (bookList.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book b : bookList) {
            System.out.println(b);
        }
    }

    public static void displayMembers() {
        System.out.println("===== MEMBERS =====");

        if (memberList.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        for (Member m : memberList) {
            System.out.println(m);
        }
    }

    public static void displayLoans() {
        System.out.println("===== LOANS =====");

        if (loanList.isEmpty()) {
            System.out.println("No loans found.");
            return;
        }

        for (Loan l : loanList) {
            System.out.println(l);
            System.out.println("--------------------");
        }
    }

    public static void display() {
        displayMembers();
        System.out.println();

        displayBooks();
        System.out.println();

        displayLoans();
    }
}

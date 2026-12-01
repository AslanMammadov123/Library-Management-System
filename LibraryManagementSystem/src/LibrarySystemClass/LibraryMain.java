package LibrarySystemClass;

import java.util.*;

import Book.Book;
import IsARelation.GeneralFictionBook;
import HasARelation.Loan;
import HasARelation.Member;
import IsARelation.ResearchBook;


public class LibraryMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		LibrarySystem system = new LibrarySystem();

        int choice;

        do {
            displayMenu();
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addMemberInput(system);
                    break;

                case 2:
                    addBookInput(system);
                    break;

                case 3:
                    addLoanInput(system);
                    break;

                case 4:
                    searchMemberInput(system);
                    break;

                case 5:
                    searchBookInput(system);
                    break;

                case 6:
                    deleteLoanInput(system);
                    break;

                case 7:
                    system.display();
                    break;

                case 8:
                    System.out.println("Total revenue from fines: " + system.calculateTotalRevenue());
                    break;

                case 9:
                    System.out.println("Total books created: " + Book.getTotalBooks());
                    break;

                case 0:
                    System.out.println("Program finished.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void displayMenu() {
        System.out.println("\n===== LIBRARY SYSTEM MENU =====");
        System.out.println("1. Add Member");
        System.out.println("2. Add Book");
        System.out.println("3. Add Loan");
        System.out.println("4. Search Member");
        System.out.println("5. Search Book");
        System.out.println("6. Delete Loan");
        System.out.println("7. Display All");
        System.out.println("8. Calculate Total Revenue");
        System.out.println("9. Show Total Books Created");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void addMemberInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter member ID: ");
        String id = input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter email: ");
        String email = input.nextLine();

        Member member = new Member(id, name, email);
        system.addMember(member);

        System.out.println("Member added successfully.");
    }

    public static void addBookInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.println("1. General Fiction");
        System.out.println("2. Research Book");
        System.out.print("Choose book type: ");
        int type = input.nextInt();
        input.nextLine();

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine();

        System.out.print("Enter price per day: ");
        double price = input.nextDouble();
        input.nextLine();

        Book book;

        if (type == 1) {
            System.out.print("Enter genre: ");
            String genre = input.nextLine();

            book = new GeneralFictionBook(isbn, price, genre);
        } else if (type == 2) {
            System.out.print("Enter service fee: ");
            double fee = input.nextDouble();
            input.nextLine();

            book = new ResearchBook(isbn, price, fee);
        } else {
            System.out.println("Invalid book type.");
            return;
        }

        boolean added = system.addBook(book);

        if (added) {
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Book with this ISBN already exists.");
        }
    }

    public static void addLoanInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter loan ID: ");
        int loanID = input.nextInt();
        input.nextLine();

        System.out.print("Enter member ID: ");
        String memberID = input.nextLine();

        Member member = system.searchMemberByID(memberID);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter book ISBN: ");
        String isbn = input.nextLine();

        Book book = system.searchBookByISBN(isbn);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }

        System.out.print("Enter borrow date: ");
        String borrowDate = input.nextLine();

        System.out.print("Enter due date: ");
        String dueDate = input.nextLine();

        System.out.print("Enter late days: ");
        int lateDays = input.nextInt();
        input.nextLine();

        Loan loan = new Loan(loanID, member, book, borrowDate, dueDate, lateDays);
        system.addLoan(loan);

        System.out.println("Loan added successfully.");
    }

    public static void searchMemberInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter member ID: ");
        String id = input.nextLine();

        Member member = system.searchMemberByID(id);

        if (member == null) {
            System.out.println("Member not found.");
        } else {
            System.out.println(member);
        }
    }

    public static void searchBookInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine();

        Book book = system.searchBookByISBN(isbn);

        if (book == null) {
            System.out.println("Book not found.");
        } else {
            System.out.println(book);
        }
    }

    public static void deleteLoanInput(LibrarySystem system) {
    	
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Enter loan ID: ");
        int loanID = input.nextInt();
        input.nextLine();

        boolean deleted = system.deleteLoan(loanID);

        if (deleted) {
            System.out.println("Loan deleted successfully.");
        } else {
            System.out.println("Loan not found.");
        }

	}

}

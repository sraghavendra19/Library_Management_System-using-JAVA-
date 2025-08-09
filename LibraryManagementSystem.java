import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return String.format("Title: %s | Author: %s | ISBN: %s", title, author, isbn);
    }
}

public class LibraryManagementSystem {
    private List<Book> books = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    private void printMenu() {
        System.out.println("\n--- Library Menu ---");
        System.out.println("1. Add book\n2. View all books\n3. Search by title\n4. Remove by ISBN\n5. Exit");
        System.out.print("Choose: ");
    }

    private void addBook() {
        sc.nextLine(); // consume newline
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();
        books.add(new Book(title, author, isbn));
        System.out.println("Book added.");
    }

    private void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book b : books) System.out.println(b);
    }

    private void searchByTitle() {
        sc.nextLine();
        System.out.print("Enter title to search: ");
        String q = sc.nextLine().toLowerCase();
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(q)) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No books found with that title.");
    }

    private void removeByIsbn() {
        sc.nextLine();
        System.out.print("Enter ISBN to remove: ");
        String isbn = sc.nextLine();
        Book toRemove = null;
        for (Book b : books) if (b.getIsbn().equals(isbn)) { toRemove = b; break; }
        if (toRemove != null) { books.remove(toRemove); System.out.println("Removed."); }
        else System.out.println("No book with that ISBN.");
    }

    public void start() {
        while (true) {
            printMenu();
            int choice = sc.nextInt();
            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: searchByTitle(); break;
                case 4: removeByIsbn(); break;
                case 5: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    public static void main(String[] args) {
        LibraryManagementSystem app = new LibraryManagementSystem();
        app.start();
    }
} 
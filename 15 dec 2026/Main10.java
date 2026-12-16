import java.util.ArrayList;

// Parent class
class LibraryItem {
    int id;
    String title;
    int year;

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;

        System.out.println("LibraryItem constructor called");
    }

    // Copy constructor
    LibraryItem(LibraryItem other) {
        this(other.id, other.title, other.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double calculateLateFee(int days) {
        return 0;
    }

    boolean canBorrow() {
        return true;
    }
}

// Book class
class Book extends LibraryItem {
    String author;
    int pages;

    // Parameterized constructor
    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;

        System.out.println("Book constructor called");
    }

    // Copy constructor
    Book(Book other) {
        this(other.id, other.title, other.year,
             other.author, other.pages);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 2;
    }
}

// ReferenceBook class
class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    // Parameterized constructor
    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        this.isRestricted = isRestricted;

        System.out.println("ReferenceBook constructor called");
    }

    // Copy constructor
    ReferenceBook(ReferenceBook other) {
        this(other.id, other.title, other.year,
             other.author, other.pages,
             other.edition, other.isRestricted);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    boolean canBorrow() {
        return !isRestricted;
    }

    @Override
    double calculateLateFee(int days) {
        return 0;
    }
}

// Magazine class
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Parameterized constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);

        this.issueNumber = issueNumber;
        this.publisher = publisher;

        System.out.println("Magazine constructor called");
    }

    // Copy constructor
    Magazine(Magazine other) {
        this(other.id, other.title, other.year,
             other.issueNumber, other.publisher);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 1;
    }
}

// Main class
public class Main10 {
    public static void main(String[] args) {

        // Creating objects
        System.out.println("Creating Library Items\n");

        Book book1 = new Book(
                101, "Java Programming", 2024,
                "James Gosling", 500
        );

        System.out.println();

        ReferenceBook ref1 = new ReferenceBook(
                102, "Computer Science Encyclopedia", 2023,
                "John Smith", 800, 3, true
        );

        System.out.println();

        Magazine magazine1 = new Magazine(
                103, "Technology Today", 2025,
                12, "Tech Publications"
        );

        // Creating duplicate objects
        System.out.println("\nCreating Duplicate Objects\n");

        Book bookCopy = new Book(book1);

        Magazine magazineCopy = new Magazine(magazine1);

        // Creating placeholder object
        Book placeholderBook = new Book(
                104, "Unknown Book", 0,
                "Unknown Author", 0
        );

        // Storing all objects in one collection
        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(book1);
        items.add(ref1);
        items.add(magazine1);
        items.add(bookCopy);
        items.add(magazineCopy);
        items.add(placeholderBook);

        // Displaying details
        System.out.println("\n===== LIBRARY ITEMS =====");

        for (LibraryItem item : items) {

            System.out.println("\n----------------------");

            item.display();

            if (item.canBorrow()) {
                System.out.println("Borrow Status: Allowed");
            } else {
                System.out.println("Borrow Status: Not Allowed");
            }

            System.out.println(
                    "Late Fee for 5 Days: Rs. "
                    + item.calculateLateFee(5)
            );
        }

        // Total item count
        System.out.println("\nTotal Library Items: " + items.size());
    }
}
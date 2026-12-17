class LibraryManagement {

    String ISBN;
    String title;
    String author;

    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println();
    }

    // Constructor
    LibraryManagement(String isbn, String t, String a) {

        ISBN = isbn;
        title = t;
        author = a;

        totalBooks++;
    }

    // Display individual book details
    void displayDetails() {

        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Display total books
    static void displayTotalBooks() {

        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {

        LibraryManagement b1 =
                new LibraryManagement("101", "Java Programming", "James");

        LibraryManagement b2 =
                new LibraryManagement("102", "Python Basics", "Guido");

        LibraryManagement b3 =
                new LibraryManagement("103", "C Programming", "Dennis");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();

        // Access static method without object
        LibraryManagement.displayTotalBooks();
    }
}
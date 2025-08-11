package com.company;

// Main.java
public class Main {
    public static void main(String[] args) {
        // Create Library
        Library library = new Library();

        // Add Books
        library.addBook(new Book("Java Basics", "John Doe"));
        library.addBook(new Book("OOP Concepts", "Jane Smith"));
        library.addBook(new Book("Data Structures", "Mark Johnson"));

        // Create Users
        User user1 = new User("Alice");
        User user2 = new User("Bob");

        // Show available books
        library.showBooks();

        // Issue and return books
        library.issueBook("Java Basics", user1);
        library.issueBook("Java Basics", user2); // Should show not available
        library.returnBook("Java Basics", user1);
        library.issueBook("Java Basics", user2); // Now available

        // Final book list
        library.showBooks();
    }
}


//Assignment 6
class Book {

    String title;
    String author;
    double price;

    Book(String title) {
        this.title = title;
        this.author = "Unknown";
        this.price = 0.0;
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0;
    }

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }
}

public class A6_Book {

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics");
        Book b2 = new Book("Python Essentials", "John Doe");
        Book b3 = new Book("C++ Advanced", "Jane Smith", 39.99);

        b1.display();
        System.out.println();
        b2.display();
        System.out.println();
        b3.display();
    }
}

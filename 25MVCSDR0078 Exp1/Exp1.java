class Book {
    String title;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        title = "Dishum";
        author = "Gouse";
        price = 250.0;
    }

    // 2. Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // 3. Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 200.0;
    }

    // Method to display book details
    void display() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}

// Driver Class
public class Exp1{
    public static void main(String[] args) {

        // Object using default constructor
        Book b1 = new Book();

        // Object using parameterized constructor
        Book b2 = new Book("Java Programming", "Rajesh", 520.0);

        // Object using overloaded constructor
        Book b3 = new Book("Python Basics", "Shiva");

        // Display details
        b1.display();
        b2.display();
        b3.display();
    }
}

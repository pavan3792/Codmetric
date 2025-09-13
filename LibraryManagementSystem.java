import java.util.ArrayList;
import java.util.Scanner;

class Book 
{
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author) 
    {
        this.title = title;
        this.author = author;
        this.isAvailable = true; // By default, new books are available
    }

    void display() 
    {
        System.out.println("Title: " + title + ", Author: " + author + ", Available: " + (isAvailable ? "Yes" : "No"));
    }
}

public class LibraryManagementSystem 
    {
    private static ArrayList<Book> books = new ArrayList<>();

    public static void addBook(String title, String author)
    {
        books.add(new Book(title, author));
        System.out.println("Book added successfully!");
    }

    public static void borrowBook(String title) 
    {
        for (Book book : books) 
         {
            if (book.title.equalsIgnoreCase(title)) 
             {
                if (book.isAvailable) 
                 {
                    book.isAvailable = false;
                    System.out.println("You have borrowed: " + title);
                } 
                else 
                {
                    System.out.println("Sorry, this book is not available.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public static void returnBook(String title) 
     {
        for (Book book : books) 
          {
            if (book.title.equalsIgnoreCase(title)) 
             {
                if (!book.isAvailable) 
                {
                    book.isAvailable = true;
                    System.out.println("Book returned successfully!");
                } else 
                {
                    System.out.println("This book was not borrowed.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public static void displayBooks() 
       {
        if (books.isEmpty()) 
         {
            System.out.println("No books in the library.");
            return;
        }
        for (Book book : books) 
         {
            book.display();
        }
    }

    public static void main(String[] args) 
      {
        Scanner sc = new Scanner(System.in);
        int choice;
        do 
	{
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();
                    addBook(title, author);
                    break;
                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    borrowBook(borrowTitle);
                    break;
                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    returnBook(returnTitle);
                    break;
                case 4:
                    displayBooks();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } 
	while (choice != 5);

        sc.close();
    }
}
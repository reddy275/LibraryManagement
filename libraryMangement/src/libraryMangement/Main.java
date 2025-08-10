package libraryMangement;

import java.util.Scanner;

public class Main {
	 public static void main(String[] args) {
	        Library library = new Library();
	        Scanner sc = new Scanner(System.in);

	        // Sample data
	        library.addBook(new Book(1, "Java Basics", "James Gosling"));
	        library.addBook(new Book(2, "OOP Concepts", "Bjarne Stroustrup"));
	        library.addUser(new User(101, "Alice"));
	        library.addUser(new User(102, "Bob"));

	        int choice;
	        do {
	            System.out.println("\n=== Library Management System ===");
	            System.out.println("1. Show Books");
	            System.out.println("2. Show Users");
	            System.out.println("3. Issue Book");
	            System.out.println("4. Return Book");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    library.showBooks();
	                    break;
	                case 2:
	                    library.showUsers();
	                    break;
	                case 3:
	                    System.out.print("Enter Book ID to issue: ");
	                    library.issueBook(sc.nextInt());
	                    break;
	                case 4:
	                    System.out.print("Enter Book ID to return: ");
	                    library.returnBook(sc.nextInt());
	                    break;
	                case 5:
	                    System.out.println("Exiting...");
	                    break;
	                default:
	                    System.out.println("Invalid choice!");
	            }
	        } while (choice != 5);

	        sc.close();
	    }

}

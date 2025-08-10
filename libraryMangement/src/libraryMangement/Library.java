package libraryMangement;

import java.util.ArrayList;

public class Library {
	private ArrayList<Book> books = new ArrayList<>();
	private ArrayList<User> users = new ArrayList<>();

	public void addBook(Book book) {
		books.add(book);
	}

	public void addUser(User user) {
		users.add(user);
	}

	public void showBooks() {
		System.out.println("\n=== Book List ===");
		for (Book b : books) {
			System.out.println(b);
		}
	}

	public void showUsers() {
		System.out.println("\n=== User List ===");
		for (User u : users) {
			System.out.println(u);
		}
	}

	public void issueBook(int bookId) {
		for (Book b : books) {
			if (b.getId() == bookId) {
				if (!b.isIssued()) {
					b.issue();
					System.out.println("Book issued successfully!");
				} else {
					System.out.println("Book already issued!");
				}
				return;
			}
		}
		System.out.println("Book not found!");
	}

	public void returnBook(int bookId) {
		for (Book b : books) {
			if (b.getId() == bookId) {
				if (b.isIssued()) {
					b.returnBook();
					System.out.println("Book returned successfully!");
				} else {
					System.out.println("Book was not issued!");
				}
				return;
			}
		}
		System.out.println("Book not found!");
	}

}

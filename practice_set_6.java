import java.util.ArrayList;

class Book {
	int bookId;
	String bookName;
	String authorName;
	public Book(int bookId, String bookName, String authorName){
		this.bookId=bookId;
		this.bookName=bookName;
		this.authorName=authorName;
	}
	
	public void displayBook() {
	    System.out.println("Book ID: " + bookId);
	    System.out.println("Book Name: " + bookName);
	    System.out.println("Author Name: " + authorName);
	    System.out.println("---------------------------");
	}
}
public class practice_set_6 {
	public static void main(String[] args) {
		ArrayList<Book> bookList = new ArrayList<>();
		
		bookList.add(new Book(1, "Story Book", "Nikhil"));
		bookList.add(new Book(2, "Horror Book", "Pratik"));
		bookList.add(new Book(3, "Comic Book", "Sahil"));
		
		for(Book b: bookList) {
			b.displayBook();
		}
	}
}
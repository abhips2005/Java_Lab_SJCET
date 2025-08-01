class Book {
	String title;
	String author;
	final int bookID;
	static int bookCounter = 1000;
	static final String LIBRARY_NAME = "Central Library";
	Book (){
		title = "Unknown";
		author = "Unknown";
		bookID = bookCounter;
		
	}
	Book(String title , String author){
		title = this.title;
		author = this.author;
		bookID = bookCounter;
		bookCounter++;
		
	}
	
	public void displayInfo(){
		System.out.println("Book title :" + title);
		System.out.println("Book author :" + author);
		System.out.println("Book ID :" + bookID);
	}
	
	public void displayInfo(boolean showLibrary) {
		if (showLibrary = true) {
			System.out.println("Library name :" + LIBRARY_NAME );
		}
	}
	
	public static void displayTotalBooks() {
		System.out.println("Total books : " + bookCounter);
	}
}
public class Exercise {

	public static void main(String[] args) {
		Book book = new Book();
		Book b1 = new Book("Harry Potter" , "Human");

	}

}

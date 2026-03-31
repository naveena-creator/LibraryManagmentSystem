package ainl;

	import java.util.ArrayList;
	import java.util.Iterator;


	public class Library {

	    private ArrayList<Book> al = new ArrayList<>();

	    public void addBook(Book b) {
	        al.add(b);
	        System.out.println("Book added successfully");
	    }

	    public void display() {
	        if (al.isEmpty()) {
	            System.out.println("No books are added");
	        } else {
	            for (int i = 0; i < al.size(); i++) {
	                al.get(i).display();
	                System.out.println("-------------");
	            }
	        }
	    }
	public void searchBookById(int id) {
	    boolean isFound = false;

	    if (al.isEmpty()) {
	        System.out.println("No books are added");
	    } else {
	        for (int i = 0; i < al.size(); i++) {
	            Book b = al.get(i);

	            if (b.getId() == id) {
	                System.out.println("Book found");
	                b.display();
	                isFound = true;
	            }
	        }
	    }

	    if (!isFound) {
	        System.out.println("Book id is not match");
	    }
	}
	public void searchBookByAuthor(String author) {
	    boolean isFound = false;

	    if (al.isEmpty()) {
	        System.out.println("Books are not added");
	    } else {
	        for (int i = 0; i < al.size(); i++) {
	            Book b = al.get(i);

	            if (b.getAuthor().equalsIgnoreCase(author)) {
	                System.out.println("Book found");
	                b.display();
	                isFound = true;
	            }
	        }
	    }

	    if (!isFound) {
	        System.out.println("No book author matches");
	    }
	}
	public void removeBookById(int id) {
	    Iterator<Book> it = al.iterator();
	    boolean removed = false;

	    if (al.isEmpty()) {
	        System.out.println("No books are added");
	    } else {
	        while (it.hasNext()) {
	            Book b = it.next();

	            if (b.getId() == id) {
	                it.remove();
	                System.out.println("Successfully removed book");
	                removed = true;
	            }
	        }
	    }
	}
	}
	
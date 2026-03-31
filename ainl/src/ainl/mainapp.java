package ainl;
import java.util.Scanner;

public class mainapp {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Library l = new Library();
	        boolean start = true;

	        while (start) {

	            System.out.println("Enter your choice");
	            System.out.println("1) ADD BOOK");
	            System.out.println("2) SHOW BOOKS");
	            System.out.println("3) SEARCH BOOK BY ID");
	            System.out.println("4) SEARCH BOOK BY AUTHOR");
	            System.out.println("5) REMOVE BOOK BY ID");
	            System.out.println("6) EXIT");

	            int ch = sc.nextInt();

	            switch (ch) {

	                case 1:
	                    System.out.println("Enter Book ID");
	                    int id = sc.nextInt();
	                    sc.nextLine();

	                    System.out.println("Enter Book Title");
	                    String title = sc.nextLine();

	                    System.out.println("Enter Book Author");
	                    String author = sc.nextLine();

	                    System.out.println("Enter Book Cost");
	                    int cost = sc.nextInt();

	                    System.out.println("Enter Book Pages");
	                    int pages = sc.nextInt();

	                    Book b = new Book(title, author, cost, pages, id);
	                    l.addBook(b);
	                    break;

	                case 2:
	                    l.display();
	                    break;

	                case 3:
	                    System.out.println("Enter ID");
	                    int sid = sc.nextInt();
	                    l.searchBookById(sid);
	                    break;

	                case 4:
	                    System.out.println("Enter Author");
	                    sc.nextLine();
	                    String sauthor = sc.nextLine();
	                    l.searchBookByAuthor(sauthor);
	                    break;

	                case 5:
	                    System.out.println("Enter ID");
	                    int rid = sc.nextInt();
	                    l.removeBookById(rid);
	                    break;

	                case 6:
	                    start = false;
	                    System.out.println("thankyou");
	                    break;

	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	    }
	}


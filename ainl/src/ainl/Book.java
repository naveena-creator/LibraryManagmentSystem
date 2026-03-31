package ainl;

public class Book {
		    private String title;
		    private String author;
		    private int cost;
		    private int noOfPages;
		    private int id;

		    public Book() {
		    }
		    public Book(String title, String author, int cost, int noOfPages, int id) {
		        this.title = title;
		        this.author = author;
		        this.cost = cost;
		        this.noOfPages = noOfPages;
		        this.id = id;
		    }


		    public String getTitle() {
		        return title;
		    }

		    public void setTitle(String title) {
		        this.title = title;
		    }

		    public String getAuthor() {
		        return author;
		    }

		    public void setAuthor(String author) {
		        this.author = author;
		    }

		    public int getCost() {
		        return cost;
		    }

		    public void setCost(int cost) {
		        this.cost = cost;
		    }

		    public int getNoOfPages() {
		        return noOfPages;
		    }

		    public void setNoOfPages(int noOfPages) {
		        this.noOfPages = noOfPages;
		    }

		    public int getId() {
		        return id;
		    }

		    public void setId(int id) {
		        this.id = id;
		    }

		    public void display() {
		        System.out.println("Book ID: " + getId());
		        System.out.println("Book Title: " + getTitle());
		        System.out.println("Book Author: " + getAuthor());
		        System.out.println("Book No of Pages: " + getNoOfPages());
		        System.out.println("Book Cost: " + getCost());
		    }
		
	}

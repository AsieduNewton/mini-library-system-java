public class Book {

    private String title;
    private String author; 
    private int yearPublished;
    private String isbn = "ISBN";

    public Book(){

    }

    public Book(String title, String author, int yearPublished, String isbn) {
        if((title == null) || (title.trim().isEmpty())) throw new IllegalArgumentException("Name Cannot Be Empty");
        if((author == null) || (author.trim().isEmpty())) throw new IllegalArgumentException("Author's Name Cannot Be Empty");
        if((isbn == null) || (isbn.trim().isEmpty())) throw new IllegalArgumentException("ISBN Cannot Be Empty");

        this.title = title.trim();
        this.author = author.trim();
        this.yearPublished = yearPublished;
        this.isbn = isbn.trim();
       
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public int getYearPublished(){
        return yearPublished;
    }

    public String getISBN(){
        return isbn;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', year=" + yearPublished + "}";
    }
}

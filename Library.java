import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<User> users;
    private List<History> histories;

    public Library(){
        books = new ArrayList<>();
        users = new ArrayList<>();
        histories = new ArrayList<>();
    }

    public List<Book> getBooks(){
        return new ArrayList<>(books);
    }

    public List<User> getUsers(){
        return new ArrayList<>(users);
    }

    public List<History> getHistories(){
        return new ArrayList<>(histories);
    }

    //1️⃣ Add book
    public void addBook(Book book){
        if(book == null) throw new IllegalArgumentException("Book cannot be null");
        if(books.contains(book)) throw new IllegalArgumentException("Book Already Exist");

        books.add(book);
    }

    //2️⃣ Remove book
    public void removeBook(Book book){
        if(book == null) throw new IllegalArgumentException("Book cannot be null");
        //if(!books.contains(book)) throw new IllegalArgumentException("Book doesn't Exist");

        books.remove(book);
    }

    //3️⃣ Search book
    public Book searchBook(Book book){
        if(book == null) throw new IllegalArgumentException("Sorry, "+book+" is not available!");

       if(book.equals(book)){
            return book;
        }
        return null;
       }

    //4️⃣ Display books
    public void DisplayBooks(){
        for(int i = 0; i < books.size(); i++){
            books.get(i);
            }
        }

    //5️⃣ Count books
    public int countBooks(){
        return books.size();
    }
}
    /*  1️⃣ Add book
        2️⃣ Remove book
        3️⃣ Search book
        4️⃣ Display books
        5️⃣ Count books
        6️⃣ Borrow book
        7️⃣ Return book 
    */


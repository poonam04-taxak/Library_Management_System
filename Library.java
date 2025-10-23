import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library(){
        books = new ArrayList<>();
    }

    public void addBook(Book book){
        books.add(book);
        System.out.println(book.getTitle() + "added to library.");
    }
    public void showBooks(){
        System.out.println("\nAvailable Books: ");
        for(Book book : books){
            System.out.println(book);
        }
    }

    public void issueBook(String title){
        for(Book book : books){
            if(book.getTitle().equalsIgnoreCase(title)){
            book.issueBook();
            return;
        }
    }
    System.out.println("Sorry! Book not Found!");
}

public void returnBook(String title){
    for(Book book : books){
        if(book.getTitle().equalsIgnoreCase(title)){
        book.returnBook();
        return;
    }
}
System.out.println("Sorry Book not Found!");
}
}
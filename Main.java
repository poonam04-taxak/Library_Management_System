public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Java ", "James Gosling");
        Book b2 = new Book("Spring Boot  ", "Craig Walls");

        library.addBook(b1);
        library.addBook(b2);

        library.showBooks();
        library.issueBook("Java");
        library.returnBook("Java");

        library.showBooks();

        User user1 = new User("Poonam Taxak", 1);
        System.out.println("\n" + user1);
    }
}

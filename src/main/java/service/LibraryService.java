package service;

import model.Book;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book);
    }

    public void listBooks() {
        if (books.isEmpty()) System.out.println("No books yet!");
        else books.forEach(System.out::println);
    }

    public void removeBook(String title) {
        books.removeIf(b -> b.getTitle().equalsIgnoreCase(title));
        System.out.println("Book removed (if it existed).");
    }

    public void findBook(String title) {
        books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Book not found.")
                );
    }
}

import model.Book;
import service.LibraryService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Find Book");
            System.out.println("4. Remove Book");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    library.addBook(new Book(title, author, year));
                }
                case 2 -> library.listBooks();
                case 3 -> {
                    System.out.print("Search title: ");
                    library.findBook(sc.nextLine());
                }
                case 4 -> {
                    System.out.print("Title to remove: ");
                    library.removeBook(sc.nextLine());
                }
                case 0 -> {
                    System.out.println("Bye ");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}

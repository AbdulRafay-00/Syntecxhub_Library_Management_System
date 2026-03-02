import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    System.out.print("Enter Book ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Publisher Name: ");
                    String publisher = scanner.nextLine();

                    BooksDetail book = new BooksDetail(id, name, author, publisher);
                    library.addBooksDetail(book);
                    break;

                case "2":

                    System.out.print("Enter Book ID to search: ");
                    String searchId = scanner.nextLine();
                    library.searchBooksDetail(searchId);
                    break;

                case "3":

                    System.out.print("Enter Book ID to remove: ");
                    String removeId = scanner.nextLine();
                    library.removeBooksDetail(removeId);
                    break;

                case "4":
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
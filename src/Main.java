import service.Library;
import model.Book;
import model.Member;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            // TODO: Step 1 — show menu
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // TODO: Add Book
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayAllBook();
                    break;

                case 3:
                    // TODO: Register Member
                    System.out.print("Enter Member ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = scanner.nextLine();
                    library.registerMember(new Member(memberId, name));
                    break;

                case 4:
                    // TODO: Issue Book
                    System.out.print("Enter Member ID: ");
                    int mId = scanner.nextInt();
                    System.out.print("Enter Book ID: ");
                    int bId = scanner.nextInt();
                    library.issueBook(mId, bId);
                    break;

                case 5:
                    // TODO: Return Book
                    System.out.print("Enter Member ID: ");
                    int rmId = scanner.nextInt();
                    System.out.print("Enter Book ID: ");
                    int rbId = scanner.nextInt();
                    library.returnBook(rmId, rbId);
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}

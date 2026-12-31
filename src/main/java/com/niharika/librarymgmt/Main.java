
package com.niharika.librarymgmt;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        Library l1 = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            choice = getValidInt(sc, "Enter choice: ");

            switch (choice) {

                case 1:
                    int bookId = getPositiveInt(sc, "Enter book ID: ");

                    if (Library.bookExists(bookId)) {
                        System.out.println("A book with this ID already exists!");
                    } else {
                        System.out.println("Enter book title: ");
                        String title = sc.nextLine();

                        System.out.println("Enter book author: ");
                        String author = sc.nextLine();

                        l1.addBook(bookId, title, author);
                    }
                    break;

                case 2:
                    int userId = getPositiveInt(sc, "Enter user ID: ");

                    if (Library.userExists(userId)) {
                        System.out.println("A user with this ID already exists!");
                    } else {
                        System.out.println("Enter user name: ");
                        String user = sc.nextLine();

                        l1.registerUser(userId, user);
                    }
                    break;

                case 3:
                    l1.showBooks();
                    break;

                case 4:
                    int bId = getPositiveInt(sc, "Enter book ID: ");

                    if (!Library.bookExists(bId)) {
                        System.out.println("Book not found.");
                    } else if (Library.isIssued(bId)) {
                        System.out.println("Book is already issued.");
                    } else {
                        int uId = getPositiveInt(sc, "Enter user ID: ");
                        l1.issueBook(bId, uId);
                    }
                    break;

                case 5:
                    int b1Id = getPositiveInt(sc, "Enter book ID: ");

                    if (!Library.bookExists(b1Id)) {
                        System.out.println("Book not found.");
                    } else {
                        int u1Id = getPositiveInt(sc, "Enter user ID: ");
                        l1.returnBook(b1Id, u1Id);
                    }
                    break;

                case 6:
                    System.out.println("Closing....");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-6.");
            }

        } while (choice != 6);

        sc.close();
    }

    public static void showMenu() {
        System.out.println(" ----MENU----");
        System.out.println("1. Add Book");
        System.out.println("2. Register User");
        System.out.println("3. Show Books");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
    }

    public static int getValidInt(Scanner sc, String message) {

        while (true) {
            System.out.println(message);

            if (sc.hasNextInt()) {
                int number = sc.nextInt();
                sc.nextLine();
                return number;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    public static int getPositiveInt(Scanner sc, String message) {

        while (true) {
            int number = getValidInt(sc, message);

            if (number > 0) {
                return number;
            }

            System.out.println("ID must be greater than zero.");
        }
    }
}

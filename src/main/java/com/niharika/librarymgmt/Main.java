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
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    if(Library.bookExists(bookId)){
                        System.out.println("A book with this ID already exists!");
                    }
                    else{
                        System.out.println("Enter book title: ");
                        String title = sc.nextLine();

                        System.out.println("Enter book author: ");
                        String author = sc.nextLine();

                        l1.addBook(bookId, title, author);
                    }
                    break;
                case 2:
                    System.out.println("Enter user ID: ");
                    int userId = sc.nextInt();
                    sc.nextLine();
                    if(Library.userExists(userId)){
                        System.out.println("A user with this ID already exists!");
                    }
                    else{
                        System.out.println("Enter user name: ");
                        String user = sc.nextLine();

                        l1.registerUser(userId, user);
                    }

                    break;
                case 3:
                    l1.showBooks();
                    break;
                case 4:
                    System.out.println("Enter book ID: ");
                    int bId = sc.nextInt();
                    if(!Library.bookExists(bId)){
                        System.out.println("Book not found.");
                    }
                    else if(Library.isIssued(bId)){
                        System.out.println("Book is already issued.");
                    }
                    else{
                        System.out.println("Enter user ID: ");
                        int uId = sc.nextInt();

                        l1.issueBook(bId, uId);
                    }

                    break;
                case 5:
                    System.out.println("Enter book ID: ");
                    int b1Id = sc.nextInt();
                    if(!Library.bookExists(b1Id)){
                        System.out.println("Book not found.");
                    }
                    else{
                        System.out.println("Enter user ID: ");
                        int u1Id = sc.nextInt();

                        l1.returnBook(b1Id, u1Id);
                    }
                    break;
                case 6:
                    System.out.println("Closing....");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 6);
    }
    public static void showMenu(){
        System.out.println(" ----MENU----");
        System.out.println("1. Add Book");
        System.out.println("2. Register User");
        System.out.println("3. Show Books");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Exit");
        System.out.println("Enter choice: ");
    }
}

//auto increment of ids

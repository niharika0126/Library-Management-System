package com.niharika.librarymgmt;

import java.sql.*;
import java.time.LocalDate;
import java.sql.SQLIntegrityConstraintViolationException;

public class Library {

    void addBook(int bookId, String title, String author)
            throws SQLException, ClassNotFoundException {

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "insert into books(book_id, title, author) values (?, ?, ?)")) {

            ps.setInt(1, bookId);
            ps.setString(2, title);
            ps.setString(3, author);

            try {
                ps.executeUpdate();
                System.out.println("Book added successfully!");

            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("A book with this ID already exists!");
            }
        }
    }

    static boolean bookExists(int bookId) throws SQLException, ClassNotFoundException {
        String query = "SELECT book_id FROM books WHERE book_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    void registerUser(int userId, String name) throws SQLException {

        if (userId <= 0) {
            System.out.println("User ID must be a positive number.");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("User name cannot be empty.");
            return;
        }

        String query = "INSERT INTO user(user_id, name) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);
            ps.setString(2, name.trim());

            ps.executeUpdate();
            System.out.println("User added successfully.");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("A user with this ID already exists.");
        }
    }

    static boolean userExists(int userId) throws SQLException, ClassNotFoundException {
        String query = "SELECT user_id FROM user WHERE user_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    void showBooks() throws SQLException {
        String query = "SELECT * FROM books";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;
                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");

                System.out.println(
                        "Book Id: " + id +
                                ", Title: " + title +
                                ", Author: " + author
                );
            }
            if (!found) {
                System.out.println("No books available.");
            }
        }

    }

    static boolean isIssued(int bookId) throws SQLException {
        String query = "select * from issue_record where book_id = ? and return_date is null";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }

    }

    void issueBook(int bookId, int userId) throws SQLException {

        try (Connection con = DatabaseConnection.getConnection()) {

            // 1. Check whether the book exists
            String bookQuery = "SELECT book_id FROM books WHERE book_id = ?";

            try (PreparedStatement ps1 = con.prepareStatement(bookQuery)) {
                ps1.setInt(1, bookId);

                try (ResultSet rs1 = ps1.executeQuery()) {
                    if (!rs1.next()) {
                        System.out.println("Book not found.");
                        return;
                    }
                }
            }

            // 2. Check whether the user exists
            String userQuery = "SELECT user_id FROM user WHERE user_id = ?";

            try (PreparedStatement ps2 = con.prepareStatement(userQuery)) {
                ps2.setInt(1, userId);

                try (ResultSet rs2 = ps2.executeQuery()) {
                    if (!rs2.next()) {
                        System.out.println("User not found.");
                        return;
                    }
                }
            }

            // 3. Check whether the book is already issued
            String issueQuery = "SELECT book_id FROM issue_record WHERE book_id = ? AND return_date IS NULL";

            try (PreparedStatement ps3 = con.prepareStatement(issueQuery)) {
                ps3.setInt(1, bookId);

                try (ResultSet rs3 = ps3.executeQuery()) {
                    if (rs3.next()) {
                        System.out.println("Book is already issued.");
                        return;
                    }
                }
            }

            // 4. Issue the book
            String insertQuery =
                    "INSERT INTO issue_record(book_id, user_id, issue_date) VALUES (?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
                ps.setInt(1, bookId);
                ps.setInt(2, userId);
                ps.setDate(3, java.sql.Date.valueOf(LocalDate.now()));

                ps.executeUpdate();
                System.out.println("Book issued successfully.");
            }
        }
    }

    void returnBook(int bookId, int userId) throws SQLException {
        try (Connection con = DatabaseConnection.getConnection()) {

            String bookQuery = "select * from books where book_id = ?";

            try (PreparedStatement ps1 = con.prepareStatement(bookQuery)) {
                ps1.setInt(1, bookId);

                try (ResultSet rs1 = ps1.executeQuery()) {
                    if (!rs1.next()) {
                        System.out.println("Book not found.");
                        return;
                    }
                }
            }

            String userQuery = "select * from user where user_id = ?";

            try (PreparedStatement ps2 = con.prepareStatement(userQuery)) {
                ps2.setInt(1, userId);
                try (ResultSet rs2 = ps2.executeQuery()) {
                    if (!rs2.next()) {
                        System.out.println("User not found.");
                        return;
                    }
                }
            }

            String issueQuery = "select * from issue_record where book_id = ? and user_id = ? and return_date is null";

            try (PreparedStatement ps3 = con.prepareStatement(issueQuery)) {
                ps3.setInt(1, bookId);
                ps3.setInt(2, userId);
                try (ResultSet rs3 = ps3.executeQuery()) {
                    if (!rs3.next()) {
                        System.out.println("Book is not issued by the given user");
                        return;
                    }
                }
            }

            String updateQuery = "UPDATE issue_record SET return_date = ? " +
                    "WHERE book_id = ? AND user_id = ? AND return_date IS NULL";
            try (PreparedStatement ps4 = con.prepareStatement(updateQuery)) {

                ps4.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
                ps4.setInt(2, bookId);
                ps4.setInt(3, userId);

                ps4.executeUpdate();

                System.out.println("Book returned successfully.");
            }


        }
    }
}




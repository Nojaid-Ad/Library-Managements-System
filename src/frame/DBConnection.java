package frame;

import java.sql.*;
import java.time.LocalDate;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DBConnection {

    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    static {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {

            stmt.execute("PRAGMA foreign_keys = ON;");
            String settingsTable = "CREATE TABLE IF NOT EXISTS settings(id INTEGER DEFAULT 1,isDarkMode INTEGER DEFAULT 1)";
            stmt.execute(settingsTable);
            String createBooksTable = """
            CREATE TABLE IF NOT EXISTS books (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                author TEXT NOT NULL,
                type TEXT NOT NULL,
                isbn TEXT UNIQUE,
                language TEXT,
                pages INTEGER,
                publish_date TEXT,
                is_booked INTEGER DEFAULT 0
            );
        """;
            stmt.execute(createBooksTable);

            String createUsersTable = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                phone_number TEXT NOT NULL UNIQUE,
                email TEXT NOT NULL UNIQUE,
                address TEXT
            );
            """;
            stmt.execute(createUsersTable);

            String createBookedBooks = """
            CREATE TABLE IF NOT EXISTS booked_books (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER NOT NULL,
                book_id INTEGER NOT NULL,
                booked_date TEXT ,
                expected_return_date TEXT ,
                returned_date TEXT,
                status TEXT DEFAULT 'Booked',
                                       
                FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
                FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
            );
            """;
            stmt.execute(createBookedBooks);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database Error: " + e.getMessage());
        }
        insertSampleData();
    }
// بيانات وهمية جاهزة توفير وقت  

    public static void insertSampleData() {
        String insertUserSQL = "INSERT OR IGNORE INTO users (name, phone_number, email, address) VALUES (?, ?, ?, ?)";
        String insertBookSQL = "INSERT OR IGNORE INTO books (title, author, type, isbn, language, pages, publish_date, is_booked) VALUES (?, ?, ?, ?, ?, ?, ?, 1)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement userStmt = conn.prepareStatement(insertUserSQL); PreparedStatement bookStmt = conn.prepareStatement(insertBookSQL)) {

                Object[][] users = {
                    {"نجيد عبدالله", "0934550039", "nojaid@example.com", "ليبيا الجميل"},
                    {"أحمد عمر", "0923456789", "ahmed.omar@example.ly", "طرابلس، ليبيا"},
                    {"سارة علي", "+218912345678", "sarah.ali@example.com", "بنغازي، ليبيا"},
                    {"محمد القطراني", "0944123456", "mohammed.q@example.ly", "مصراتة، ليبيا"},
                    {"ليلى حسن", "+218923456789", "leila.hassan@example.net", "سبها، ليبيا"},
                    {"خالد الصادق", "0912345678", "khaled.s@example.ly", "طرابلس، ليبيا"}
                };

                for (Object[] user : users) {
                    userStmt.setString(1, (String) user[0]);
                    userStmt.setString(2, (String) user[1]);
                    userStmt.setString(3, (String) user[2]);
                    userStmt.setString(4, (String) user[3]);
                    userStmt.addBatch();
                }
                userStmt.executeBatch();

                Object[][] books = {
                    {"Java Programming", "Herbert Schildt", "Programming", "978-0071808552", "English", 928, "2018-04-27"},
                    {"Clean Code", "Robert C. Martin", "Programming", "978-0132350884", "English", 464, "2008-08-01"},
                    {"Python Crash Course", "Eric Matthes", "Programming", "978-1593276034", "English", 544, "2019-05-03"},
                    {"Introduction to Algorithms", "Thomas H. Cormen", "IT", "978-0262033848", "English", 1312, "2009-07-31"},
                    {"البرمجة بلغة جافا", "خالد النجار", "Programming", "978-9770901835", "Arabic", 350, "2015-01-15"}
                };

                for (Object[] book : books) {
                    bookStmt.setString(1, (String) book[0]);
                    bookStmt.setString(2, (String) book[1]);
                    bookStmt.setString(3, (String) book[2]);
                    bookStmt.setString(4, (String) book[3]);
                    bookStmt.setString(5, (String) book[4]);
                    bookStmt.setInt(6, (Integer) book[5]);
                    bookStmt.setString(7, (String) book[6]);
                    bookStmt.addBatch();
                }
                bookStmt.executeBatch();

                conn.commit();
                System.out.println("Sample data inserted successfully.");

            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error inserting sample data: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Connection error: " + e.getMessage());
        }
    }

    public static void createDarkModeRowIfNotExists() {
        String sql = "INSERT INTO settings (id, isDarkMode) "
                + "SELECT 1, 0 WHERE NOT EXISTS (SELECT 1 FROM settings WHERE id = 1)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateThemeSetting(boolean isDark) {
        String sql = "UPDATE settings SET isDarkMode = ? WHERE id = 1";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, isDark ? 1 : 0);
            stmt.executeUpdate();
            StaticValues.isDarkMode = isDark;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean loadSettingData() {
        String sql = "SELECT isDarkMode FROM settings WHERE id = 1";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int mode = rs.getInt("isDarkMode");
                return mode == 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static int getUsersCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM users";

        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching user count: " + e.getMessage());
        }

        return count;
    }

    public static int getBooksCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM books";

        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching book count: " + e.getMessage());
        }

        return count;
    }

    public static int getBookedBooksCount() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM booked_books";

        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error fetching book count: " + e.getMessage());
        }

        return count;
    }

    public static void updateOverdueStatus() {
        String sql = "UPDATE booked_books SET status = 'Overdue' "
                + "WHERE status = 'Booked' AND expected_return_date < ?";

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String today = LocalDate.now().toString();
            pstmt.setString(1, today);
            int updatedRows = pstmt.executeUpdate();
            if (updatedRows > 0) {
                JOptionPane.showMessageDialog(null,
                        updatedRows + " book(s) have been marked as Overdue because their return date has passed.",
                        "Overdue Update",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "No overdue books found at this time.",
                        "Overdue Update",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(null, "Error updating overdue status: " + ex.getMessage());
        }
    }

    public static void readBooksData(DefaultTableModel model) {
        String sql = "SELECT * FROM books";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id"),
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("type"),
                    rs.getString("language"),
                    rs.getObject("pages") != null ? rs.getInt("pages") : "-",
                    rs.getString("publish_date"),
                    rs.getInt("is_booked") == 1 ? "Yes" : "No"
                };
                model.addRow(data);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void searchBooksData(JComboBox combo, String txt, DefaultTableModel model) {
        String comboSelected = combo.getSelectedItem().toString();
        String sql = switch (comboSelected) {
            case "Title" ->
                "SELECT * FROM books WHERE title LIKE ?";

            case "Author" ->
                "SELECT * FROM books WHERE author LIKE ?";
            case "ISBN" ->
                "SELECT * FROM books WHERE isbn LIKE ?";
            case "ID" ->
                "SELECT * FROM books WHERE id = ?";
            case "Language" ->
                "SELECT * FROM books WHERE language LIKE ?";
            default ->
                "SELECT * FROM books WHERE title LIKE ?";
        };

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (comboSelected.equals("ID")) {
                try {
                    stmt.setInt(1, Integer.parseInt(txt));
                } catch (NumberFormatException ex) {
                    stmt.setInt(1, 1);
                }
            } else {
                stmt.setString(1, "%" + txt + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {
                model.setRowCount(0);
                while (rs.next()) {
                    Object[] data = {
                        rs.getInt("id"),
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("type"),
                        rs.getString("language"),
                        rs.getObject("pages") != null ? rs.getInt("pages") : "-",
                        rs.getString("publish_date"),
                        rs.getInt("is_booked") == 1 ? "Yes" : "No"
                    };
                    model.addRow(data);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void searchBookedBooks(JComboBox combo, String txt, DefaultTableModel model) {
        String comboSelected = combo.getSelectedItem().toString();
        String sql = switch (comboSelected) {

            case "Book Title" ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE b.title LIKE ?
            """;

            case "User Name" ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE u.name LIKE ?
            """;
            case "ISBN" ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE b.isbn LIKE ?
            """;
            case "Phone Number" ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE u.phone_number LIKE ?
            """;
            case "ID" ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE bb.id = ?
            """;
            default ->
                """
                SELECT
                bb.id,
                u.name AS user_name,
                u.phone_number,
                b.title AS book_title,
                b.isbn,
                bb.booked_date,
                COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                COALESCE(bb.status,'Booked') AS status
                FROM booked_books bb
                JOIN users u ON bb.user_id = u.id
                JOIN books b ON bb.book_id = b.id
                WHERE b.title LIKE ?
            """;
        };

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (comboSelected.equals("ID")) {
                try {
                    stmt.setInt(1, Integer.parseInt(txt));
                } catch (NumberFormatException ex) {
                    stmt.setInt(1, 1);
                }
            } else {
                stmt.setString(1, "%" + txt + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {
                model.setRowCount(0);
                while (rs.next()) {
                    Object[] data = {
                        rs.getInt("id"),
                        rs.getString("user_name"),
                        rs.getString("phone_number"),
                        rs.getString("book_title"),
                        rs.getString("isbn"),
                        rs.getString("booked_date"),
                        rs.getString("expected_return_date"),
                        rs.getString("returned_date"),
                        rs.getString("status")
                    };
                    model.addRow(data);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void searchInBorrwedBooks(JComboBox combo, String txt, DefaultTableModel model, DefaultTableModel usersModel) {
        String comboSelected = combo.getSelectedItem().toString();
        String sql = switch (comboSelected) {

            case "ISBN" ->
                "SELECT * FROM books WHERE isbn LIKE ?";

            case "User ID" ->
                "SELECT * FROM users WHERE id = ?";

            case "Book ID" ->
                "SELECT * FROM books WHERE id = ?";

            case "User Name" ->
                "SELECT * FROM users WHERE name LIKE ?";

            case "Phone Number" ->
                "SELECT * FROM users WHERE phone_number LIKE ?";

            case "Book Title" ->
                "SELECT * FROM books WHERE title LIKE ?";
            default ->
                "SELECT * FROM books WHERE title LIKE ?";
        };

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (comboSelected.equals("Book ID") || comboSelected.equals("User ID")) {
                try {
                    stmt.setInt(1, Integer.parseInt(txt));
                } catch (NumberFormatException ex) {
                    stmt.setInt(1, 1);
                }
            } else {
                stmt.setString(1, "%" + txt + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {

                if (comboSelected.equals("Book ID") || comboSelected.equals("ISBN") || comboSelected.equals("Book Title")) {
                    model.setRowCount(0);
                    while (rs.next()) {

                        Object[] data = {
                            rs.getInt("id"),
                            rs.getString("isbn"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("type"),
                            rs.getString("language"),
                            rs.getObject("pages") != null ? rs.getInt("pages") : "-",
                            rs.getString("publish_date"),
                            rs.getInt("is_booked") == 1 ? "Yes" : "No"
                        };
                        model.addRow(data);

                    }
                } else {
                    usersModel.setRowCount(0);
                    while (rs.next()) {

                        Object[] data = {
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("phone_number"),
                            rs.getString("email"),
                            rs.getString("address"),};
                        usersModel.addRow(data);

                    }
                }

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void searchUser(JComboBox combo, String txt, DefaultTableModel usersModel) {
        String comboSelected = combo.getSelectedItem().toString();
        String sql = switch (comboSelected) {

            case "ID" ->
                "SELECT * FROM users WHERE id = ?";

            case "User Name" ->
                "SELECT * FROM users WHERE name LIKE ?";

            case "Phone Number" ->
                "SELECT * FROM users WHERE phone_number LIKE ?";

            case "Email" ->
                "SELECT * FROM users WHERE email LIKE ?";
            default ->
                "SELECT * FROM users WHERE title LIKE ?";
        };

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (comboSelected.equals("ID")) {
                try {
                    stmt.setInt(1, Integer.parseInt(txt));
                } catch (NumberFormatException ex) {
                    stmt.setInt(1, 1);
                }
            } else {
                stmt.setString(1, "%" + txt + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {

                usersModel.setRowCount(0);
                while (rs.next()) {

                    Object[] data = {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone_number"),
                        rs.getString("email"),
                        rs.getString("address"),};
                    usersModel.addRow(data);

                }

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void addBook(String title, String author, String type, String isbn, String lang, int pages, Date publishDate, boolean isBooked, DefaultTableModel model) {
        String insertSQL = """
            INSERT INTO books (title, author, type, isbn, language, pages, publish_date, is_booked)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        if ((!title.isEmpty() && !author.isEmpty() && !type.isEmpty() && !isbn.isEmpty()) && (!title.equals("Book Title") && !author.equals("Author Name") && !type.equals("Book Category") && !isbn.equals("Book Number(ISBN") && !publishDate.toString().equals("Publish Date YY-MM-DD"))) {
            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                pstmt.setString(1, title);
                pstmt.setString(2, author);
                pstmt.setString(3, type);
                pstmt.setString(4, isbn);
                pstmt.setString(5, lang);
                pstmt.setInt(6, pages);
                pstmt.setString(7, publishDate.toString());
                pstmt.setInt(8, isBooked ? 1 : 0);

                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Book added successfully!");

                String query = "SELECT id FROM books WHERE isbn = ?";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setString(1, isbn);
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            int id = rs.getInt("id");
                            Object[] data = {id, isbn, title, author, type, lang, pages, publishDate.toString(), isBooked ? "Yes" : "No"};
                            model.addRow(data);
                        }
                    }
                }
                pstmt.close();
                conn.close();
            } catch (SQLException ex) {

                JOptionPane.showMessageDialog(null, "A book with the same ISBN already exists in the library. Please check the ISBN number and try again.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Oops! You missed some required fields.");
        }
    }

    public static void adduser(String name, String phoneNumber, String email, String address) {

        String sql = "INSERT INTO users "
                + "(name, phone_number, email, address) "
                + "VALUES (? , ? , ? , ?)";

        if ((!name.isEmpty() && !phoneNumber.isEmpty() && !email.isEmpty()) && !name.equals("User Name") && !phoneNumber.equals("Phone Number") && !email.equals("Email")) {
            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql);) {
                pstmt.setString(1, name);
                pstmt.setString(2, phoneNumber);
                pstmt.setString(3, email);
                pstmt.setString(4, address);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "This phone number or email already exists. Please try a different one.", "Duplicate Phone Number or Email", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Oops! You missed some required fields.");
        }
    }

    public static void updateUser(String name, String phoneNumber, String email, String address, int id) {
        String sql = "UPDATE users SET name = ?, phone_number = ?, email = ?, address = ? WHERE id = ?";

        if ((!name.isEmpty() && !phoneNumber.isEmpty() && !email.isEmpty())
                && !name.equals("User Name")
                && !phoneNumber.equals("Phone Number")
                && !email.equals("Email")) {

            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, name);
                pstmt.setString(2, phoneNumber);
                pstmt.setString(3, email);
                pstmt.setString(4, address);
                pstmt.setInt(5, id);

                int updatedRows = pstmt.executeUpdate();

                if (updatedRows > 0) {
                    JOptionPane.showMessageDialog(null, "User information updated successfully.", "Update Successful", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "No user found with the provided phone number.", "User Not Found", JOptionPane.WARNING_MESSAGE);
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "An error occurred while updating the user. Please check the details and try again.", "Update Error", JOptionPane.ERROR_MESSAGE);
            }

        } else {
            JOptionPane.showMessageDialog(null, "Please fill in all the required fields.", "Missing Information", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void deleteUser(int id) {
        if (id <= 0) {
            JOptionPane.showMessageDialog(null, "Please select a user from the table before deleting.", "No User Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to delete this user?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM users WHERE id = ?";

            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                int deletedRows = pstmt.executeUpdate();

                if (deletedRows > 0) {
                    JOptionPane.showMessageDialog(null, "User deleted successfully.", "Deletion Successful", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "No user found with the provided ID.", "User Not Found", JOptionPane.WARNING_MESSAGE);
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "An error occurred while deleting the user.", "Deletion Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void addBorrowedBook(int userID, int bookID, String due, String status) {
        String sql = "INSERT INTO booked_books(user_id, book_id, booked_date, expected_return_date, returned_date ,status) VALUES(?, ?, ?, ?, ?, ?)";
        String updateBookStatus = "UPDATE books SET is_booked = ? WHERE id = ?";
        String checkBookSql = "SELECT bb.user_id, b.is_booked "
                + "FROM books b "
                + "LEFT JOIN booked_books bb ON b.id = bb.book_id "
                + "WHERE b.id = ? "
                + "ORDER BY bb.id DESC "
                + "LIMIT 1";

        try (Connection conn = getConnection(); PreparedStatement checkStmt = conn.prepareStatement(checkBookSql);) {
            checkStmt.setInt(1, bookID);
            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next()) {
                    int lastUserID = rs.getInt("user_id");
                    int isBooked = rs.getInt("is_booked");

                    if (status.equals("Booked") && isBooked == 0) {
                        JOptionPane.showMessageDialog(null, "This book is already booked by someone else.");
                        return;
                    }
                    if (status.equals("Returned")) {
                        if (isBooked == 1) {
                            JOptionPane.showMessageDialog(null, "This book is already returned.");
                            return;
                        }
                        if (userID != lastUserID) {
                            JOptionPane.showMessageDialog(null, "Only the user who booked this book can return it.");
                            return;
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Book not found with ID: " + bookID);
                    return;
                }
            }
            try (PreparedStatement pstmt = conn.prepareStatement(sql); PreparedStatement updateStmt = conn.prepareStatement(updateBookStatus)) {

                String today = LocalDate.now().toString();
                pstmt.setInt(1, userID);
                pstmt.setInt(2, bookID);
                pstmt.setString(3, today);
                pstmt.setString(4, due);
                pstmt.setString(5, status.equals("Returned") ? today : "Not retruned yet");
                pstmt.setString(6, status);
                updateStmt.setInt(1, status.equals("Returned") ? 1 : 0);
                updateStmt.setInt(2, bookID);
                pstmt.executeUpdate();
                updateStmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Book borrowing registered successfully");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error inserting borrowed book: " + ex.getMessage());

            }
        } catch (SQLException ex) {
        }

    }

    public static void updateBook(int id, String title, String author, String type, String isbn, String lang, int pages, Date publishDate, boolean isBooked) {
        String update = """
            UPDATE books SET title = ?, author = ?, type = ?, isbn = ?, language = ?, pages = ?, publish_date = ?, is_booked = ? WHERE id = ?
        """;

        if ((!title.isEmpty() && !author.isEmpty() && !type.isEmpty() && !isbn.isEmpty()) || (!title.equals("Book Title") && author.equals("Author Name") && !type.equals("Book Category") && !isbn.equals("Book Number(ISBN") && publishDate.toString().equals("Publish Date YY-MM-DD"))) {
            try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(update)) {
                pstmt.setString(1, title);
                pstmt.setString(2, author);
                pstmt.setString(3, type);
                pstmt.setString(4, isbn);
                pstmt.setString(5, lang);
                pstmt.setInt(6, pages);
                pstmt.setString(7, publishDate.toString());
                pstmt.setInt(8, isBooked ? 1 : 0);
                pstmt.setInt(9, id);

                int rowEffected = pstmt.executeUpdate();

                if (rowEffected > 0) {
                    JOptionPane.showMessageDialog(null, "Book updated successfully (ID: " + id + ")");
                } else {
                    JOptionPane.showMessageDialog(null, "Book not found! select a row from table");
                }
                pstmt.close();
                conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Oops! You missed some required fields.");
        }
    }

    public static void deleteBook(int id) {
        String sql = "DELETE from books where id = ?";

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsEffected = pstmt.executeUpdate();
            if (rowsEffected > 0) {
                JOptionPane.showMessageDialog(null, "Book deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "No book found with the given ID.");
            }
            pstmt.close();
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error deleting book: " + ex.getMessage());

        }
    }

    public static void readUsersData(DefaultTableModel model) {
        String sql = "SELECT * FROM users";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone_number"),
                    rs.getString("email"),
                    rs.getString("address")};
                model.addRow(data);

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    public static void readBookedBooks(DefaultTableModel model) {
        String sql = """
                       SELECT
                       bb.id,
                       u.name AS user_name,
                       u.phone_number,
                       b.title AS book_title,
                       b.isbn,
                       bb.booked_date,
                       COALESCE(bb.expected_return_date,'YYYY-MM-DD') AS expected_return_date,
                       COALESCE(bb.returned_date,'YYYY-MM-DD') AS returned_date,
                       COALESCE(bb.status,'Booked') AS status
                       FROM booked_books bb
                       JOIN users u ON bb.user_id = u.id
                       JOIN books b ON bb.book_id = b.id
            """;

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id"),
                    rs.getString("user_name"),
                    rs.getString("phone_number"),
                    rs.getString("book_title"),
                    rs.getString("isbn"),
                    rs.getString("booked_date"),
                    rs.getString("expected_return_date"),
                    rs.getString("returned_date"),
                    rs.getString("status")
                };
                model.addRow(data);

            }
            stmt.close();
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

}

package hdm.mi.se2.noniya;

import java.sql.*;
import java.util.ArrayList;

public class Database {
    private static String DB_URL = "jdbc:sqlite:noniya.db";

    public static void setTestURL() {
        DB_URL = "jdbc:sqlite:test.db";
    }

    public static Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL);
        // FK-Constraints in SQLite pro Verbindung aktivieren
        conn.createStatement().execute("PRAGMA foreign_keys = ON");
        return conn;
    }

    public static void init() {
        String createUsersSQL = """
            CREATE TABLE IF NOT EXISTS users (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL UNIQUE,
                stars INTEGER DEFAULT 0
            );
        """;

        String createCardsSQL = """
            CREATE TABLE IF NOT EXISTS cards (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                userId INTEGER NOT NULL,
                front TEXT NOT NULL,
                back TEXT NOT NULL,
                FOREIGN KEY(userId) REFERENCES users(id)
            );
        """;

        try (Connection conn = connect();
             Statement statement = conn.createStatement()) {
            statement.execute(createUsersSQL);
            statement.execute(createCardsSQL);
            System.out.println("Database connected");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void createUser(String userName) throws SQLException {
        // Tabellen sicherstellen, falls init() übersprungen wurde
        init();
        String sql = "INSERT INTO users (name) VALUES (?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.executeUpdate();
        }
        System.out.println("User created: " + userName);
    }

    public static void deleteUser(String userName) throws SQLException {
        String sql = "DELETE FROM users WHERE name = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userName);
            ps.executeUpdate();
        }
        System.out.println("User deleted: " + userName);
    }

    public static void renameUser(String userName, String newUsername) throws SQLException {
        String sql = "UPDATE users SET name = ? WHERE name = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newUsername);
            ps.setString(2, userName);
            int result = ps.executeUpdate();
            if (result == 0) {
                System.out.println("User not found: " + userName);
            } else {
                System.out.println("User renamed: " + userName + " -> " + newUsername);
            }
        }
    }

    public static User getUser(String userName) throws SQLException {
        String sql = "SELECT * FROM users WHERE name = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userName);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(rs.getInt("id"), rs.getString("name"), rs.getInt("stars"));
            }
            return null;
        }
    }

    public static ArrayList<User> getAllUsers() throws SQLException {
        String sql = "SELECT * FROM users";
        try (Connection conn = connect();
             Statement statement = conn.createStatement()) {
            ResultSet rs = statement.executeQuery(sql);
            ArrayList<User> userList = new ArrayList<>();
            while (rs.next()) {
                userList.add(new User(rs.getInt("id"), rs.getString("name"), rs.getInt("stars")));
            }
            return userList;
        }
    }

    public static void createCard(int userId, String front, String back) throws SQLException {
        String sql = "INSERT INTO cards (userId, front, back) VALUES (?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, front);
            ps.setString(3, back);
            ps.executeUpdate();
        }
        System.out.println("Card created: " + front + ", " + back);
    }

    public static void deleteCard(int id) throws SQLException {
        String sql = "DELETE FROM cards WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        System.out.println("Card deleted: " + id);
    }

    public static void editCard(int id, String front, String back) throws SQLException {
        String sql = "UPDATE cards SET front = ?, back = ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            // Indizes entsprechen der SQL-Position: SET front=1, back=2 — WHERE id=3
            ps.setInt(3, id);
            ps.setString(1, front);
            ps.setString(2, back);
            int result = ps.executeUpdate();
            if (result == 0) {
                System.out.println("Card not found: " + id);
            } else {
                System.out.println("Card updated: " + front + ", " + back);
            }
        }
    }

    public static Card getCard(int id) throws SQLException {
        String sql = "SELECT * FROM cards WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Card(rs.getInt("id"), rs.getInt("userId"), rs.getString("front"), rs.getString("back"));
            }
            return null;
        }
    }

    public static void addStars(int userId, int amount) throws SQLException {
        String sql = "UPDATE users SET stars = stars + ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, amount);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    public static ArrayList<Card> getAllCardsFromUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM cards WHERE userId = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            ArrayList<Card> cardList = new ArrayList<>();
            while (rs.next()) {
                cardList.add(new Card(rs.getInt("id"), rs.getInt("userId"), rs.getString("front"), rs.getString("back")));
            }
            return cardList;
        }
    }
}

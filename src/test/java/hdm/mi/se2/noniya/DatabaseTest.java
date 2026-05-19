package hdm.mi.se2.noniya;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
User:
- create
- delete
- rename
- get
- duplicate user

Card:
- create
- delete
- edit
- get
- create (invalid userId)
*/

public class DatabaseTest {

    void clearTestDatabase() throws SQLException {
        Connection conn = Database.connect();
        conn.createStatement().execute("DELETE FROM cards");
        conn.createStatement().execute("DELETE FROM users");
    }

    @BeforeEach
    void init() throws SQLException {
        Database.setTestURL();
        Database.init();
        clearTestDatabase();
    }

    @Test
    public void createUser_valid() throws Exception {
        Database.createUser("Test");
        User user = Database.getUser("Test");
        Assertions.assertNotNull(user);
        assertEquals("Test", user.getName());
    }

    @Test
    public void createUser_duplicate() throws Exception {
        Database.createUser("Test");
        try {
            Database.createUser("Test");
            Assertions.fail();
        } catch (SQLException e) {
            Assertions.assertTrue(true);
        }
    }

    @Test
    public void deleteUser_valid() throws Exception {
        Database.createUser("Test");
        Database.deleteUser("Test");
        User user = Database.getUser("Test");
        Assertions.assertNull(user);
    }

    @Test
    public void renameUser_valid() throws Exception {
        Database.createUser("Test");
        Database.renameUser("Test", "NewTest");
        User user = Database.getUser("Test");
        Assertions.assertNull(user);
        User newUser = Database.getUser("NewTest");
        Assertions.assertNotNull(newUser);
        Assertions.assertEquals("NewTest", newUser.getName());
    }

    @Test
    public void createCard_valid() throws Exception {
        Database.createUser("Test");
        User user = Database.getUser("Test");
        Assertions.assertNotNull(user);
        Database.createCard(user.getId(), "Front", "Back");
        ArrayList<Card> cards = Database.getAllCardsFromUserId(user.getId());
        Assertions.assertNotNull(cards);
        assertEquals("Front", cards.getFirst().getFront());
        assertEquals("Back", cards.getFirst().getBack());
    }

    @Test
    public void createCard_invalidUserId() throws Exception {
        try {
            Database.createCard(1, "Front", "Back");
            Assertions.fail();
        } catch (SQLException e) {
            System.out.println(e);
            Assertions.assertTrue(true);
        }
    }
}

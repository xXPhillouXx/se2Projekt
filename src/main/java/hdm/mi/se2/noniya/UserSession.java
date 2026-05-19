package hdm.mi.se2.noniya;

import java.util.ArrayList;

// Flüchtiger Zustand — geht bei App-Neustart verloren
public class UserSession {
    private static User currentUser;

    public static boolean isSoundOn = true;

    public static ArrayList<Lessons.Exercise> currentQuestions = null;
    public static ArrayList<Lessons.Exercise> errorList = new ArrayList<>();

    public static void setUser(User user) { currentUser = user; }
    public static User getUser() { return currentUser; }
    public static void clearUser() { currentUser = null; }

    public static boolean section1Complete = false;
    public static boolean section2Complete = false;
    public static boolean section3Complete = false;
    public static boolean section4Complete = false;
    public static boolean section5Complete = false;
}

package hdm.mi.se2.noniya;

public class User {
    private final int id;
    private String name;
    private int stars;

    public User(int id, String name, int stars) {
        this.id = id;
        this.name = name;
        this.stars = stars;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getStars() {
        return stars;
    }

    //Benötigt, da sonst nicht ausgabe Test  sondern hdm.mi.se2.noniya.User@396b00be
    @Override
    public String toString() {
        return name;
    }
}

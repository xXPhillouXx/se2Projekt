package hdm.mi.se2.noniya;

public class Card {
    private final int id;
    private final int userId;
    private String front;
    private String back;

    public Card(int id, int userId, String front, String back) {
        this.id = id;
        this.userId = userId;
        this.front = front;
        this.back = back;
    }

    public int getId() {
        return id;
    }

    public String getFront() {
        return front;
    }

    public String getBack() {
        return back;
    }

    @Override
    public String toString() {
        return "Card{" +
                "id=" + id +
                ", userId=" + userId +
                ", front='" + front + '\'' +
                ", back='" + back + '\'' +
                '}';
    }
}

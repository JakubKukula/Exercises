package java_study.day25.exercises.w3;

public abstract class Item {

    private String title;
    private final int uniqueNumber;
    private Member member;
    private static int number = 1;

    public Item(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title;
        this.uniqueNumber = number;
        number++;
    }

    public abstract double penaltyLate(int day);

    public boolean isAvailable() {
        return member == null;
    }

    public boolean assignTo(Member m) {

        if (member != null) {
            return false;
        }
        if (m.getItemList().size() == 3) {
            return false;
        }
        if (member == m) {
            return true;
        }
        member = m;
        m.borrow(this);
        return true;
    }

    public boolean returnItem(Member m) {
        if (m == null){
            throw new IllegalArgumentException("Member cannot be null");
        }
        if (member == m){
            member = null;
            m.returnItem(this);
            return true;
        }
        return false;
    }

    public Member getMember() {
        return member;
    }

    public String getTitle() {
        return title;
    }

    public int getUniqueNumber() {
        return uniqueNumber;
    }

    public static int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return title + " " + uniqueNumber;
    }
}

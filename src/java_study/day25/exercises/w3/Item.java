package java_study.day25.exercises.w3;

public abstract class Item {

    private String title;
    private final int uniqueNumber;
    private boolean available;
    private static int number = 1;

    public Item(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        this.title = title;
        this.available = true;
        this.uniqueNumber = number;
        number++;
    }

    public abstract double penaltyLate(int day);

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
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

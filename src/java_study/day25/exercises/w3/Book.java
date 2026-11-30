package java_study.day25.exercises.w3;

public class Book extends Item {

    public Book(String title) {
        super(title);
    }

    @Override
    public double penaltyLate(int day) {
        return day * 0.50;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

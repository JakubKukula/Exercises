package java_study.day25.exercises.w3;

public class Film extends Item{

    public Film(String title) {
        super(title);
    }

    @Override
    public double penaltyLate(int day) {
        return (day * 2) >= 20 ? 20 : day * 2;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

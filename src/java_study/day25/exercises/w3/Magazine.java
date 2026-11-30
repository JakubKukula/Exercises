package java_study.day25.exercises.w3;

public class Magazine extends Item{

    public Magazine(String title) {
        super(title);
    }

    @Override
    public double penaltyLate(int day) {
        return day * 0.20;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

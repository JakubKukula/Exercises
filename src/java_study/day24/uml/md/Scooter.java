package java_study.day24.uml.md;

public class Scooter extends Vehicle{

    public Scooter(String model) {
        super(model);
    }

    @Override
    public double pricePerHour() {
        return 8.0;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

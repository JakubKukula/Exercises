package java_study.day24.uml.md;

public class Bike extends Vehicle {

    public Bike(String model) {
        super(model);
    }

    @Override
    public double pricePerHour() {
        return 5.0;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

package java_study.day24.uml.md;

public class Car extends Vehicle {

    private final int seats;

    public Car(String model, int seats) {
        super(model);
        if (seats < 2 || seats > 9) {
            throw new IllegalArgumentException("Wrong sits place");
        }
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    @Override
    public double pricePerHour() {
        return seats > 5 ? (seats * 10 - 50) + 30 : 30;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

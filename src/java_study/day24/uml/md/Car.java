package java_study.day24.uml.md;

public class Car extends Vehicle {

    private final int seats;

    public Car(String model, int sitsPlace) {
        super(model);
        if (sitsPlace < 2) {
            throw new IllegalArgumentException("Wrong sits place");
        }
        this.seats = sitsPlace;
    }

    public double calculatePrice() {
        return seats > 5 ? seats * 10 - 50 : 0;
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

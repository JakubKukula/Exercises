package java_study.day24.uml.md;

public abstract class Vehicle {

    private String model;
    private final int id;
    private static int uniqueNumber = 1;

    public Vehicle(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model name cannot be null or empty");
        }
        this.model = model;
        this.id = uniqueNumber;
        uniqueNumber++;
    }

    public abstract double pricePerHour();

    public String getModel() {
        return model;
    }

    public int getId() {
        return id;
    }

    public static int getUniqueNumber() {
        return uniqueNumber;
    }

    @Override
    public String toString() {
        return id + " " + model;
    }
}

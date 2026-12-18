package interfacee;

import java.math.BigDecimal;
import java.util.Set;
import java.util.TreeSet;

public abstract class Vehicle implements Comparable<Vehicle>{

    private String brand;
    private String registrationNumber;

    private static Set<String> registrationList = new TreeSet<>();

    public Vehicle(String brand, String registrationNumber) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be null or empty");
        }
        this.brand = brand;
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Wrong registration number");
        }
        if (!registrationList.add(registrationNumber)) {
            throw new IllegalStateException("This registration number is already in use");
        }
        this.registrationNumber = registrationNumber;
    }

    public abstract BigDecimal costPerKm();

    public String getBrand() {
        return brand;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public static Set<String> getRegistrationList() {
        return new TreeSet<>(registrationList);
    }

    @Override
    public int compareTo(Vehicle o) {
        return this.costPerKm().compareTo(o.costPerKm());
    }

    @Override
    public String toString() {
        return registrationNumber;
    }
}

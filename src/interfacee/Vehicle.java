package interfacee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public abstract class Vehicle {

    private String mark;
    private String registrationNumber;

    private static List<String> registrationList = new ArrayList<>();

    public Vehicle(String mark, String registrationNumber) {
        if (mark == null || mark.isBlank()) {
            throw new IllegalArgumentException("Mark cannot be null or empty");
        }
        this.mark = mark;
        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Wrong registration number");
        }
        if (registrationList.contains(registrationNumber)) {
            throw new IllegalStateException("This registration number is already in use");
        }
        this.registrationNumber = registrationNumber;
        registrationList.add(registrationNumber);
    }

    public abstract BigDecimal costPerKm();

    public String getMark() {
        return mark;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public List<String> getRegistrationList() {
        return registrationList;
    }

    @Override
    public String toString() {
        return registrationNumber;
    }
}

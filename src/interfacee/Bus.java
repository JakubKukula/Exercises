package interfacee;

import java.math.BigDecimal;

public class Bus extends Vehicle {

    public Bus(String brand, String registrationNumber) {
        super(brand, registrationNumber);
    }

    @Override
    public BigDecimal costPerKm() {
        return new BigDecimal("2.50");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

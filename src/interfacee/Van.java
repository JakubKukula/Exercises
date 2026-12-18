package interfacee;

import java.math.BigDecimal;

public class Van extends Vehicle implements CargoTransport{

    private final double maxLoad;
    private double currentLoad;

    public Van(String brand, String registrationNumber, double maxLoad) {
        super(brand, registrationNumber);
        if (maxLoad <= 0) {
            throw new IllegalArgumentException("Max load cannot be 0 or less");
        }
        this.maxLoad = maxLoad;
    }

    @Override
    public BigDecimal costPerKm() {
        return new BigDecimal("1.50");
    }

    @Override
    public double getMaxLoad() {
        return maxLoad;
    }

    @Override
    public double getCurrentLoad() {
        return currentLoad;
    }

    @Override
    public boolean addCargo(double loadWeight) {
        return getFreeLoad() >= loadWeight;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

package interfacee;

import java.math.BigDecimal;

public class Truck extends Vehicle implements CargoTransport {

    private final double maxLoad;
    private double currentLoad;

    public Truck(String brand, String registrationNumber, double maxLoad) {
        super(brand, registrationNumber);
        if (maxLoad <= 0) {
            throw new IllegalArgumentException("Max load cannot be 0 or less");
        }
        this.maxLoad = maxLoad;
    }

    @Override
    public BigDecimal costPerKm() {
        return new BigDecimal("3.00");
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
        if (loadWeight <= 0) {
            throw new IllegalArgumentException("Weight cannot be 0 or less");
        }
        if (getFreeLoad() < loadWeight) {
            return false;
        } else {
            currentLoad += loadWeight;
            return true;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " " + getMaxLoad();
    }
}

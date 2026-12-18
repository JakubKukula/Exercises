package interfacee;

import java.math.BigDecimal;

public class Truck extends Vehicle implements CargoTransport {

    private final double maxLoad;
    private double currencyLoad;

    public Truck(String brand, String registrationNumber, double maxLoad) {
        super(brand, registrationNumber);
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
        return currencyLoad;
    }

    @Override
    public boolean addCargo(double loadWeight) {
        return getFreeLoad() >= loadWeight;
    }

    @Override
    public String toString() {
        return super.toString() + getMaxLoad();
    }
}

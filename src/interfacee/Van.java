package interfacee;

import java.math.BigDecimal;

public class Van extends Vehicle implements CargoTransport{

    private final double maxLoad;
    private double currencyLoad;

    public Van(String brand, String registrationNumber, double maxLoad) {
        super(brand, registrationNumber);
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
        return currencyLoad;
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

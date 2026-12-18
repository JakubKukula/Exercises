package interfacee;

import java.math.BigDecimal;

public class ElectricVan extends Van implements Chargeable {

    private double batteryLvl;

    public ElectricVan(String brand, String registrationNumber, double maxLoad, double batteryLvl) {
        super(brand, registrationNumber, maxLoad);
        if (batteryLvl < 0 || batteryLvl > 100) {
            throw new IllegalArgumentException("Battery level must be from 0 to 100");
        }
        this.batteryLvl = batteryLvl;
    }

    @Override
    public double getBatteryLvl() {
        return batteryLvl;
    }

    @Override
    public void charge(double percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Charge percent cannot be 0 or less");
        }
        if (batteryLvl + percent > 100) {
            batteryLvl = 100;
        } else {
            batteryLvl += percent;
        }
    }

    @Override
    public BigDecimal costPerKm() {
        return new BigDecimal("0.60");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

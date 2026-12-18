package interfacee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Company {

    private final List<Vehicle> vehicleList;

    public Company(List<Vehicle> vehicles) {
        this.vehicleList = new ArrayList<>(vehicles);
    }

    public double allFreeLoad() {
        double result = 0;
        for (Vehicle vehicle : vehicleList) {
            if (vehicle instanceof CargoTransport cargo) {
                result += cargo.getFreeLoad();
            }
        }
        return result;
    }

    public List<Vehicle> vehiclesNeedingCharging() {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicleList) {
            if (vehicle instanceof Chargeable chargeable && chargeable.needsCharging()) {
                result.add(vehicle);
            }
        }
        return result;
    }

    public List<Vehicle> sortByCostPerKm() {
        List<Vehicle> result = new ArrayList<>(vehicleList);
        Collections.sort(result);
        return result;
    }

    public List<Vehicle> getVehicleList() {
        return new ArrayList<>(vehicleList);
    }
}

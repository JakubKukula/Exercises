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

    public BigDecimal allFreeLoad() {
        BigDecimal result = BigDecimal.ZERO;
        for (Vehicle vehicle : vehicleList) {
            if (vehicle instanceof CargoTransport) {
                result = result.add(new BigDecimal(((CargoTransport) vehicle).getFreeLoad()));
            }
        }
        return result;
    }

    public List<Vehicle> vehiclesWhoseNeedCharring() {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicleList) {
            if (vehicle instanceof Chargeable && ((Chargeable) vehicle).needsCharging()) {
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

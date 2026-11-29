package java_study.day24.uml.md;

import java.util.ArrayList;
import java.util.List;

public class Rental {

    private List<Vehicle> vehicleList;

    public Rental(List<Vehicle> vehicleList) {
        this.vehicleList = new ArrayList<>(vehicleList);
    }

    public List<Vehicle> carsWithSeats(int seats) {
        if (seats < 2 || seats > 9){
            throw new IllegalArgumentException("We dont have car with " + seats + " seats");
        }
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicleList) {
            if (vehicle instanceof Car car && car.getSeats() == seats) {
                result.add(vehicle);
            }
        }
        return result;
    }

    public Vehicle cheapest() {
        if (vehicleList == null || vehicleList.isEmpty()) {
            return null;
        }
        Vehicle result = vehicleList.getFirst();
        for (Vehicle vehicle : vehicleList) {
            if (result.pricePerHour() > vehicle.pricePerHour()) {
                result = vehicle;
            }
        }
        return result;
    }

    public double totalCost(int hour) {
        if (hour < 0) {
            throw new IllegalArgumentException("Number of hour cannot be 0 or less");
        }
        double result = 0;
        for (Vehicle vehicle : vehicleList) {
            result += vehicle.pricePerHour();
        }
        return result;
    }

    public List<Vehicle> getVehicleList() {
        return new ArrayList<>(vehicleList);
    }

    @Override
    public String toString() {
        return vehicleList + "";
    }
}

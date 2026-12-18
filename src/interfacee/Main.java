package interfacee;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Truck truck = new Truck("Volvo", "WX1001", 10000);
        Van van = new Van("Ford", "WX1002", 1200);
        ElectricVan eVan = new ElectricVan("Renault", "WX1003", 800, 15);
        Bus bus = new Bus("Solaris", "WX1004");
        ElectricVan eVan2 = new ElectricVan("Nissan", "WX1005", 600, 5);

        System.out.println(truck.addCargo(4000));           // true
        System.out.println(truck.addCargo(6000));           // true   ← dokładnie do pełna
        System.out.println(truck.addCargo(1));              // false o jeden za dużo limit to 10000
        System.out.println(van.addCargo(1500));             // false limit 1200
        System.out.println(eVan.addCargo(300));             // true
        System.out.println(eVan.getFreeLoad());             // 500
        System.out.println(eVan.needsCharging());           // true
        eVan.charge(10);
        System.out.println(eVan.needsCharging());           // false
        eVan.charge(90);
        System.out.println(eVan.getBatteryLvl());           // 100   ← nigdy ponad 100

        List<Vehicle> vehicles = new ArrayList<>(List.of(truck, van, eVan, bus, eVan2));
        Company company = new Company(vehicles);
        vehicles.clear(); // czyści kopie oryginał bez znaim
        System.out.println(company.allFreeLoad());          //2300    ← autobus pominięty
        System.out.println(company.vehiclesNeedingCharging());   // [WX01005]
        System.out.println(company.sortByCostPerKm());      // [WX1003, WX1005, WX1002, WX1004, WX1001]   ← dwa busy elektryczne mają tę samą cenę

        // truck.addCargo(0)                  → wyjątek za mała waga
        // new ElectricVan("X", "WX1007", 500, 120)   → wyjątek poza zakresem bateri
        // new Bus("MAN", "WX1001")           → wyjatek   ← ten numer już jest
        // Vehicle v = new Vehicle("X", "WX1008")      → nie stworzy sie obiektu vehicle    ← wyjątek czy błąd kompilacji?

        

    }
}

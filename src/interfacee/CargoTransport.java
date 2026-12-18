package interfacee;

public interface CargoTransport {

    double getMaxLoad();

    double getCurrentLoad();

    boolean addCargo(double loadWeight);

    default double getFreeLoad() {
        return getMaxLoad() - getCurrentLoad();
    }


}

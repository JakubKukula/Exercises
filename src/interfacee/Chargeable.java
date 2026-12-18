package interfacee;

public interface Chargeable {

    double getBatteryLvl();

    void charge(double percent);

    int LOW_BATTERY = 20;

    default boolean needsCharging() {
        return getBatteryLvl() < LOW_BATTERY;
    }
}

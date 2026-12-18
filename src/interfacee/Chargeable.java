package interfacee;

public interface Chargeable {

    int getBatteryLvl();

    void charge(int percent);

    default boolean isLessThan20Percent() {
        return getBatteryLvl() < 20;
    }
}

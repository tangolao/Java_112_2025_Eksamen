package objects;

public class ElectricCar extends Vehicles {
    private int batteryCapacity;
    private int chargeLevel;

    public int getChargeLevel() {
        return chargeLevel;
    }

    public void setChargeLevel(int chargeLevel) {
        this.chargeLevel = chargeLevel;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(int batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | brand: %s | model: %s | battery capacity: %s | charge level: %s | driveable: %s | honk: %s",
                "Electric car",
                super.getBrand(),
                super.getModel(),
                this.batteryCapacity,
                this.chargeLevel,
                super.getDriveable(),
                this.honk()
        );
    }

    @Override
    String honk() {
       return  "*plays rickroll.mp3*";
    }
}

package objects;

public class FossilCar extends Vehicles{
    private String fuelType;
    private int fuelAmount;

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public int getFuelAmount() {
        return fuelAmount;
    }

    public void setFuelAmount(int fuelAmount) {
        this.fuelAmount = fuelAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | brand: %s | model: %s | fuel type: %s | fuel amount: %s liter | driveable: %s | honk: %s",
                "Fossil car",
                super.getBrand(),
                super.getModel(),
                this.getFuelType(),
                this.getFuelAmount(),
                super.getDriveable(),
                this.honk()
        );
    }

    @Override
    String honk() {
       return "*honk honk*";
    }
}

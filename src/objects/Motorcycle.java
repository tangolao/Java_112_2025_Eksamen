package objects;

public class Motorcycle extends Vehicles  {
    private Boolean hasSidecar;
    private int engineCapacity;
    private Boolean isModified;
    private int numberOfWheels;

    @Override
    public String toString() {
        return String.format(
                "%s | brand: %s | model: %s | has side car: %s | engine capacity: %s | is modified: %s | number of wheels: %s | driveable: %s | honk: %s",
                "Motorcycle",
                super.getBrand(),
                super.getModel(),
                this.hasSidecar,
                this.engineCapacity,
                this.isModified,
                this.numberOfWheels,
                super.getDriveable(),
                this.honk()
        );
    }

    public Boolean getHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(Boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public Boolean getModified() {
        return isModified;
    }

    public void setModified(Boolean modified) {
        isModified = modified;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }


    @Override
    String honk() {
        return "*beep beep*";
    }
}

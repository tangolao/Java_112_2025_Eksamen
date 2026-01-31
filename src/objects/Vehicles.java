package objects;

abstract public class Vehicles {
    private int id;
    private String brand;
    private String model;
    private int yearModel;
    private String registrationNumber;
    private String chassisNumber;
    private Boolean driveable;
    private int numberOfSellableWheels;
    private Integer scrapyardId;
    private String type;

    abstract String honk();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYearModel() {
        return yearModel;
    }

    public void setYearModel(int yearModel) {
        this.yearModel = yearModel;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getChassisNumber() {
        return chassisNumber;
    }

    public void setChassisNumber(String chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public Boolean getDriveable() {
        return driveable;
    }

    public void setDriveable(Boolean driveable) {
        this.driveable = driveable;
    }

    public int getNumberOfSellableWheels() {
        return numberOfSellableWheels;
    }

    public void setNumberOfSellableWheels(int numberOfSellableWheels) {
        this.numberOfSellableWheels = numberOfSellableWheels;
    }

    public Integer getScrapyardId() {
        return scrapyardId;
    }

    public void setScrapyardId(Integer scrapyardId) {
        this.scrapyardId = scrapyardId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

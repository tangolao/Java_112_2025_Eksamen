import objects.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.SQLException;

import java.util.Scanner;

// Inspirasjon av JDBCAustralia Program.java med mitt eget implementasjoner for å løse eksamen
public class DatabasePopulator {

    private final ScrapyardService scrapyardService;


    public DatabasePopulator() {
        this.scrapyardService = new ScrapyardService();
    }

    public void run() throws SQLException, FileNotFoundException {
        File file = new File("vehicles.txt");

        try(Scanner scanner = new Scanner(file); Connection connection = scrapyardService.getScrapyardDB().getConnection()){
            connection.setAutoCommit(false);
            boolean autoCommit = false;
            try {
                while (scanner.hasNext()) {


                    // antall scrapyard
                    int scrapyardCount = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < scrapyardCount; i++){
                        int id = Integer.parseInt(scanner.nextLine());
                        String name = scanner.nextLine();
                        String address = scanner.nextLine();
                        String phoneNumber = scanner.nextLine();

                        Scrapyard scrapyard = new Scrapyard(id, name, address, phoneNumber);
                        this.scrapyardService.insertScrapyard(scrapyard, connection);

                        scanner.nextLine();
                    }

                    int vehiclesCount = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < vehiclesCount; i++){
                        int id = Integer.parseInt(scanner.nextLine());
                        Integer scrapyardId = Integer.parseInt(scanner.nextLine());
                        String vehicleType = scanner.nextLine();
                        String brand = scanner.nextLine();
                        String model = scanner.nextLine();
                        int yearModel = Integer.parseInt(scanner.nextLine());
                        String regNumber = scanner.nextLine();
                        String chassisNumber = scanner.nextLine();
                        Boolean driveable = Boolean.parseBoolean(scanner.nextLine());
                        int numberOfSellableWheels = Integer.parseInt(scanner.nextLine());

                        switch (vehicleType){
                            case "ElectricCar":
                                int batteryCapacity = Integer.parseInt(scanner.nextLine());
                                int chargeLevel = Integer.parseInt(scanner.nextLine());

                                ElectricCar electricCar = new ElectricCar();
                                electricCar.setId(id);
                                electricCar.setScrapyardId(scrapyardId);
                                electricCar.setBrand(brand);
                                electricCar.setModel(model);
                                electricCar.setYearModel(yearModel);
                                electricCar.setRegistrationNumber(regNumber);
                                electricCar.setChassisNumber(chassisNumber);
                                electricCar.setDriveable(driveable);
                                electricCar.setNumberOfSellableWheels(numberOfSellableWheels);

                                electricCar.setBatteryCapacity(batteryCapacity);
                                electricCar.setChargeLevel(chargeLevel);

                                this.scrapyardService.insertElectricCar(electricCar, connection);
                                break;
                            case "FossilCar":
                                String fuelType = scanner.nextLine();
                                int fuelAmount = Integer.parseInt(scanner.nextLine());

                                FossilCar fossilCar = new FossilCar();
                                fossilCar.setId(id);
                                fossilCar.setScrapyardId(scrapyardId);
                                fossilCar.setBrand(brand);
                                fossilCar.setModel(model);
                                fossilCar.setYearModel(yearModel);
                                fossilCar.setRegistrationNumber(regNumber);
                                fossilCar.setChassisNumber(chassisNumber);
                                fossilCar.setDriveable(driveable);
                                fossilCar.setNumberOfSellableWheels(numberOfSellableWheels);

                                fossilCar.setFuelType(fuelType);
                                fossilCar.setFuelAmount(fuelAmount);

                                this.scrapyardService.insertFossilCar(fossilCar, connection);
                                break;
                            case "Motorcycle":
                                Boolean hasSideCar = Boolean.parseBoolean(scanner.nextLine());
                                int engineCapacity = Integer.parseInt(scanner.nextLine());
                                Boolean isModified = Boolean.parseBoolean(scanner.nextLine());
                                int numberOfWheels = Integer.parseInt(scanner.nextLine());

                                Motorcycle motorcycle = new Motorcycle();
                                motorcycle.setId(id);
                                motorcycle.setScrapyardId(scrapyardId);
                                motorcycle.setBrand(brand);
                                motorcycle.setModel(model);
                                motorcycle.setYearModel(yearModel);
                                motorcycle.setRegistrationNumber(regNumber);
                                motorcycle.setChassisNumber(chassisNumber);
                                motorcycle.setDriveable(driveable);
                                motorcycle.setNumberOfSellableWheels(numberOfSellableWheels);

                                motorcycle.setHasSidecar(hasSideCar);
                                motorcycle.setEngineCapacity(engineCapacity);
                                motorcycle.setModified(isModified);
                                motorcycle.setNumberOfWheels(numberOfWheels);

                                this.scrapyardService.insertMotorcycle(motorcycle, connection);
                                break;
                        }
                        scanner.nextLine();
                    }

                    connection.commit();
                    break;
                }
            }  catch (SQLException sqlException) {
                connection.rollback();
                throw new RuntimeException(sqlException);
            } finally {
                connection.setAutoCommit(autoCommit);
            }
        }
    }

}

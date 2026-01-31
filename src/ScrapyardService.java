import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import objects.ElectricCar;
import objects.FossilCar;
import objects.Motorcycle;
import objects.Scrapyard;

// Inspirasjon av JDBCAustralia og med mitt egne implementasjoner
public class ScrapyardService {
    private final MysqlDataSource scrapyardDB;

    public ScrapyardService() {
        scrapyardDB = new MysqlDataSource();

        scrapyardDB.setServerName(PropertiesProvider.PROPS.getProperty("host"));
        scrapyardDB.setPortNumber(Integer.parseInt(PropertiesProvider.PROPS.getProperty("port")));
        scrapyardDB.setDatabaseName(PropertiesProvider.PROPS.getProperty("db_name"));
        scrapyardDB.setUser(PropertiesProvider.PROPS.getProperty("uname"));
        scrapyardDB.setPassword(PropertiesProvider.PROPS.getProperty("pwd"));
    }

    public MysqlDataSource getScrapyardDB() {
        return scrapyardDB;
    }

    private final static String INSERT_SCRAPYARD = "INSERT INTO Scrapyard VALUES(?, ?, ?, ?)";

    public void insertScrapyard(Scrapyard scrapyard, Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(INSERT_SCRAPYARD)) {
            statement.setInt(1, scrapyard.Id());
            statement.setString(2, scrapyard.name());
            statement.setString(3, scrapyard.address());
            statement.setString(4, scrapyard.phoneNumber());

            statement.executeUpdate();
        }
    }

    private final static String INSERT_FOSSIL_CAR = "INSERT INTO FossilCar VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public void insertFossilCar(FossilCar fossilCar, Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(INSERT_FOSSIL_CAR)) {
            statement.setInt(1, fossilCar.getId());
            statement.setString(2, fossilCar.getBrand());
            statement.setString(3, fossilCar.getModel());
            statement.setInt(4, fossilCar.getYearModel());
            statement.setString(5, fossilCar.getRegistrationNumber());
            statement.setString(6, fossilCar.getChassisNumber());
            statement.setBoolean(7, fossilCar.getDriveable());
            statement.setInt(8, fossilCar.getNumberOfSellableWheels());
            statement.setInt(9, fossilCar.getScrapyardId());
            statement.setString(10, fossilCar.getFuelType());
            statement.setInt(11, fossilCar.getFuelAmount());

            statement.executeUpdate();
        }
    }
    private final static String INSERT_ELECTRIC_CAR = "INSERT INTO ElectricCar VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public void insertElectricCar(ElectricCar electricCar, Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(INSERT_ELECTRIC_CAR)) {
            statement.setInt(1, electricCar.getId());
            statement.setString(2, electricCar.getBrand());
            statement.setString(3, electricCar.getModel());
            statement.setInt(4, electricCar.getYearModel());
            statement.setString(5, electricCar.getRegistrationNumber());
            statement.setString(6, electricCar.getChassisNumber());
            statement.setBoolean(7, electricCar.getDriveable());
            statement.setInt(8, electricCar.getNumberOfSellableWheels());
            statement.setInt(9, electricCar.getScrapyardId());
            statement.setInt(10, electricCar.getBatteryCapacity());
            statement.setInt(11, electricCar.getChargeLevel());

            statement.executeUpdate();
        }
    }
    private final static String INSERT_MOTORCYCLE = "INSERT INTO Motorcycle VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    public void insertMotorcycle(Motorcycle motorcycle, Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(INSERT_MOTORCYCLE)) {
            statement.setInt(1, motorcycle.getId());
            statement.setString(2, motorcycle.getBrand());
            statement.setString(3, motorcycle.getModel());
            statement.setInt(4, motorcycle.getYearModel());
            statement.setString(5, motorcycle.getRegistrationNumber());
            statement.setString(6, motorcycle.getChassisNumber());
            statement.setBoolean(7, motorcycle.getDriveable());
            statement.setInt(8, motorcycle.getNumberOfSellableWheels());
            statement.setInt(9, motorcycle.getScrapyardId());
            statement.setBoolean(10, motorcycle.getHasSidecar());
            statement.setInt(11, motorcycle.getEngineCapacity());
            statement.setBoolean(12, motorcycle.getModified());
            statement.setInt(13, motorcycle.getNumberOfSellableWheels());

            statement.executeUpdate();
        }
    }

    private final static String SELECT_MOTORCYCLE = "SELECT * FROM Motorcycle";

    public List<Motorcycle> selectMotorcycles(Connection connection, Boolean driveable) throws SQLException {
        List<Motorcycle> motorcycles = new ArrayList<>();

        String query = SELECT_MOTORCYCLE;

        // hvis det er annet ting vi ønsker å querye så vil denne logikken fungere så bra
        // men det er ikke noe krav om et i oppgaven
        if (driveable) {
            query = query + " WHERE Driveable = ?";
        }

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            if (driveable) {
                statement.setBoolean(1, true);
            }

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Motorcycle motorcycle = new Motorcycle();
                motorcycle.setId(resultSet.getInt("VehicleID"));
                motorcycle.setBrand(resultSet.getString("Brand"));
                motorcycle.setModel(resultSet.getString("Model"));
                motorcycle.setYearModel(resultSet.getInt("YearModel"));
                motorcycle.setRegistrationNumber(resultSet.getString("RegistrationNumber"));
                motorcycle.setChassisNumber(resultSet.getString("ChassisNumber"));
                motorcycle.setDriveable(resultSet.getBoolean("Driveable"));
                motorcycle.setNumberOfSellableWheels(resultSet.getInt("NumberOfSellableWheels"));
                motorcycle.setScrapyardId(resultSet.getInt("ScrapyardID"));

                motorcycle.setHasSidecar(resultSet.getBoolean("HasSidecar"));
                motorcycle.setEngineCapacity(resultSet.getInt("EngineCapacity"));
                motorcycle.setModified(resultSet.getBoolean("IsModified"));
                motorcycle.setNumberOfWheels(resultSet.getInt("NumberOfWheels"));

                motorcycles.add(motorcycle);
            }
        }

        return motorcycles;
    }

    private final static String SELECT_ELECTRIC_CARS = "SELECT * FROM ElectricCar";

    public List<ElectricCar> selectElectricCar(Connection connection, Boolean driveable) throws SQLException {
        List<ElectricCar> electricCars = new ArrayList<>();

        // hvis det er annet ting vi ønsker å querye så vil denne logikken fungere så bra
        // men det er ikke noe krav om et i oppgaven
        String query = SELECT_ELECTRIC_CARS;
        if (driveable) {
            query = query + " WHERE Driveable = ?";
        }

        try (PreparedStatement statement = connection.prepareStatement(query)) {

            if (driveable) {
                statement.setBoolean(1, true);
            }

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                ElectricCar electricCar = new ElectricCar();
                electricCar.setId(resultSet.getInt("VehicleID"));
                electricCar.setBrand(resultSet.getString("Brand"));
                electricCar.setModel(resultSet.getString("Model"));
                electricCar.setYearModel(resultSet.getInt("YearModel"));
                electricCar.setRegistrationNumber(resultSet.getString("RegistrationNumber"));
                electricCar.setChassisNumber(resultSet.getString("ChassisNumber"));
                electricCar.setDriveable(resultSet.getBoolean("Driveable"));
                electricCar.setNumberOfSellableWheels(resultSet.getInt("NumberOfSellableWheels"));
                electricCar.setScrapyardId(resultSet.getInt("ScrapyardID"));

                electricCar.setBatteryCapacity(resultSet.getInt("BatteryCapacity"));
                electricCar.setChargeLevel(resultSet.getInt("ChargeLevel"));

                electricCars.add(electricCar);
            }

            return electricCars;
        }
    }
    private final static String SELECT_FOSSIL_CARS = "SELECT * FROM FossilCar";

    public List<FossilCar> selectFossilCar(Connection connection, Boolean driveable) throws SQLException {

        List<FossilCar> fossilCars = new ArrayList<>();

        String query = SELECT_FOSSIL_CARS;

        // hvis det er annet ting vi ønsker å querye så vil denne logikken fungere så bra
        // men det er ikke noe krav om det i oppgaven
        if (driveable) {
            query = query + " WHERE Driveable = ?";
        }

        try (PreparedStatement statement = connection.prepareStatement(query)) {

            if (driveable) {
                statement.setBoolean(1, true);
            }

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                FossilCar fossilCar = new FossilCar();
                fossilCar.setId(resultSet.getInt("VehicleID"));
                fossilCar.setBrand(resultSet.getString("Brand"));
                fossilCar.setModel(resultSet.getString("Model"));
                fossilCar.setYearModel(resultSet.getInt("YearModel"));
                fossilCar.setRegistrationNumber(resultSet.getString("RegistrationNumber"));
                fossilCar.setChassisNumber(resultSet.getString("ChassisNumber"));
                fossilCar.setDriveable(resultSet.getBoolean("Driveable"));
                fossilCar.setNumberOfSellableWheels(resultSet.getInt("NumberOfSellableWheels"));
                fossilCar.setScrapyardId(resultSet.getInt("ScrapyardID"));

                fossilCar.setFuelType(resultSet.getString("FuelType"));
                fossilCar.setFuelAmount(resultSet.getInt("FuelAmount"));

                fossilCars.add(fossilCar);
            }
            return fossilCars;
        }
    }

    public void countTotalFuelFromAllFossilCars(Connection connection) throws SQLException {
        int totalFuel = 0;

        List<FossilCar> fossilCars = selectFossilCar(connection, false);

        for (FossilCar fossilCar : fossilCars) {
            totalFuel += fossilCar.getFuelAmount();
        }

        printSeparator();
        System.out.println("Total drivstoffer summert fra alle kjøretøy.");
        System.out.printf("%s liter", totalFuel);

        System.out.println();
    }


    public void displayAllVehicles(Connection connection, Boolean driveable) throws SQLException {

        printSeparator();

        if(driveable){
            System.out.println("Alle kjøretøy som kan kjøres");
        } else {
            System.out.println("Alle kjøretøy inkludert de som ikke kan kjøres");
        }

        printSeparator();

        System.out.println("Elektriske biler");
        selectElectricCar(connection, driveable).forEach(System.out::println);
        printSeparator();

        System.out.println("Fossil biler");
        selectFossilCar(connection, driveable).forEach(System.out::println);
        printSeparator();

        System.out.println("Motorsykler");
        selectMotorcycles(connection, driveable).forEach(System.out::println);
        printSeparator();

        System.out.println();
    }

    private static final String SELECT_SCRAPYARDS = "SELECT * FROM Scrapyard";

    public List<Scrapyard> selectScrapyards(Connection connection) throws SQLException {
        List<Scrapyard> scrapyards = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(SELECT_SCRAPYARDS)) {

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Scrapyard scrapyard = new Scrapyard(
                        resultSet.getInt("ScrapyardID"),
                        resultSet.getString("Name"),
                        resultSet.getString("Address"),
                        resultSet.getString("PhoneNumber")
                );

                scrapyards.add(scrapyard);
            }
            return scrapyards;
        }
    }

    public void displayAllScrapyards(Connection connection) throws SQLException {
        printSeparator();
        System.out.println("Skraphandlersteder");
        selectScrapyards(connection).forEach(System.out::println);
        printSeparator();
        System.out.println();
    }


    public void printSeparator() {
        System.out.println("------------------------------------------------------------------------------------------");
    }
}

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Menu {


    private final ScrapyardService scrapyardService;

    public Menu() {
        scrapyardService = new ScrapyardService();
    }

    public void run() {
        try(Connection connection = scrapyardService.getScrapyardDB().getConnection(); Scanner scanner = new Scanner(System.in)) {

            // loopen fortsetter frem til return er kalt, altså fra valg 5
            while (true){
                printOptions();

                System.out.print("Velg operasjon: ");
                int chosenOption;

                // håndtere input som ikke er tall
                if(scanner.hasNextInt()) {
                    chosenOption = scanner.nextInt();
                } else {
                    System.out.println("Valget finnes ikke");
                    scanner.next();
                    continue;
                }

                switch (chosenOption){
                    case 1 -> scrapyardService.displayAllVehicles(connection, false);
                    case 2 -> scrapyardService.countTotalFuelFromAllFossilCars(connection);
                    case 3 -> scrapyardService.displayAllVehicles(connection, true);
                    case 4 -> scrapyardService.displayAllScrapyards(connection);
                    case 5 -> {
                        printMessage("Programmet avsluttes..");
                        // return stopper while loopen
                        return;
                    }
                    default -> System.out.println("Valget finnes ikke"); // Håndtere tall input men valget finnes ikke
                }
            }

        } catch (SQLException sqlException) {
            throw new RuntimeException(sqlException);
        }
    }


    public void printOptions() {
        System.out.println();
        System.out.println("Hva har du lyst til å gjøre?");
        System.out.println("----------------------------");
        System.out.println("1. Se informasjon om alle kjøretøy.");
        System.out.println("2. Se informasjon om hvor mye drivstoff som befinner seg i fossilbilene totalt.");
        System.out.println("3. Se informasjon om alle kjøretøy som er kjørbare.");
        System.out.println("4. Se informasjon om alle skraphandlersteder.");
        System.out.println("5. Avslutt programmet");
    }

    public void printMessage(String message) {
        System.out.println();
        System.out.println(message);
        System.out.println();
    }
}

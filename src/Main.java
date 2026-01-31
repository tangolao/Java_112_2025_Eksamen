import java.io.FileNotFoundException;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DatabasePopulator delEn = new DatabasePopulator();
        Menu delTo = new Menu();


        try {
            delEn.run();
            delTo.run();
        } catch (SQLException | FileNotFoundException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
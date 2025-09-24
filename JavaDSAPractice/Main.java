import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String csvFilePath = "C:\\Users\\brsku\\Downloads\\customers-100.csv";
        List<Double> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] columns = line.split(",");

                if (columns.length > 0 && !columns[0].isEmpty()) {
                    try {
                        data.add(Double.parseDouble(columns[0])); // store first column as double
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid number: " + columns[0]);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

       for (Double num : data) {
            System.out.println(num);
       }
    }
}

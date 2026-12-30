import io.CsvLoader;
import java.nio.file.Paths;

public class App {
    public static void main(String[] args) throws Exception {
        
        /*-------------Read and print CSV headers and count
        lines for stops.csv and roads.csv----------*/
        CsvLoader.printCsvHeaderAndCount(Paths.get("data/stops.csv"));
        CsvLoader.printCsvHeaderAndCount(Paths.get("data/roads.csv"));
    }
}

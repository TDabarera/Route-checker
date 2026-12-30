import io.CsvLoader;
import java.nio.file.Paths;

public class App {
    public static void main(String[] args) throws Exception {

        /*-------------Read and print CSV headers and count
        lines for stops.csv and roads.csv----------*/
        int stopCount = CsvLoader.printCsvHeaderAndCount(Paths.get("data/stops.csv"));
        int roadsCount = CsvLoader.printCsvHeaderAndCount(Paths.get("data/roads.csv"));

        String [][] stopsData = CsvLoader.loadCsvToMemory(Paths.get("data/stops.csv"), stopCount);
        String [][] roadsData = CsvLoader.loadCsvToMemory(Paths.get("data/roads.csv"), roadsCount);
    }
}

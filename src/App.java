import io.CsvLoader;
import java.util.List;
import java.nio.file.Paths;
import model.Road;
import model.Stop;

public class App {
    public static void main(String[] args) throws Exception {
        List<Stop> stops = CsvLoader.loadStops(Paths.get("data/stops.csv"));
        List<Road> roads = CsvLoader.loadRoads(Paths.get("data/roads.csv"));

        System.out.println("Loaded stops: " + stops.size());
        System.out.println("Loaded roads: " + roads.size());
    }
}

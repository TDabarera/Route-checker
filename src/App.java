import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import graph.Graph;
import io.CsvLoader;
import model.Road;
import model.Stop;
import rules.NetworkRules;
import structures.Dijkstra;
import structures.StopHashTable;
import structures.StopSorter;
import util.Helper;

public class App {
    public static void main(String[] args) throws IOException {
        List<Stop> stops = CsvLoader.loadStops(Paths.get("data/stops.csv"));
        List<Road> roads = CsvLoader.loadRoads(Paths.get("data/roads.csv"));
        NetworkRules rules = new NetworkRules();

        System.out.println("Loaded stops: " + stops.size());
        System.out.println("Loaded roads: " + roads.size());
        System.out.println(Helper.getRulesSummary(stops, roads));

        StopHashTable stopIds = new StopHashTable(stops.size());
        for (Stop stop : stops) {
            stopIds.put(stop.getStopName(), stop.getStopId());
        }

        Graph graph = new Graph(stops);
        graph.buildFromRoads(roads, rules);

        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Enter destination stop name (or type exit to quit): ");
            System.out.flush();
            if (!input.hasNextLine()) {
                System.err.println("No input is available. Run the program in a terminal that accepts input.");
                return;
            }
            String destinationName = input.nextLine().trim();
            if (destinationName.equalsIgnoreCase("exit")) {
                break;
            }
            Integer destinationStop = stopIds.get(destinationName);
            if (destinationStop == null) {
                System.out.println("Stop name was not found. Try again.");
                continue;
            }

            String choice;
            while (true) {
                System.out.print("Choose cost: 1 for travel time, 2 for fare: ");
                System.out.flush();
                if (!input.hasNextLine()) {
                    System.err.println("No input is available. Run the program in a terminal that accepts input.");
                    return;
                }
                choice = input.nextLine().trim();
                if (choice.equals("1") || choice.equals("2")) {
                    break;
                }
                System.out.println("Enter 1 or 2.");
            }

            int costType = choice.equals("1") ? Dijkstra.TRAVEL_TIME : Dijkstra.FARE;
            int homeStop = rules.getHomeStop();
            Dijkstra.Result result = new Dijkstra().findRoutes(graph, homeStop, costType);
            result.printRouteTo(destinationStop);

            System.out.println("\nReachable stops sorted by cost:");
            int[] sortedStops = StopSorter.sortReachableStops(result);
            for (int i = 0; i < sortedStops.length; i++) {
                int stopId = sortedStops[i];
                System.out.println(graph.getStopName(stopId) + " ("
                        + result.getCostTo(stopId) + ")");
            }
        }
    }
}

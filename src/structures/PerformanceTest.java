package structures;

import java.util.Random;
import graph.Graph;

public class PerformanceTest {
    private static final int RUNS = 5;

    public static void main(String[] args) {
        int[] graphSizes = {100, 1000, 10000, 50000};
        System.out.println("vertices,roads,average_dijkstra_time_ms");

        for (int sizeIndex = 0; sizeIndex < graphSizes.length; sizeIndex++) {
            int numStops = graphSizes[sizeIndex];
            Graph graph = new Graph(numStops);
            Random random = new Random(100 + numStops);
            int roadId = 1;

            for (int stopId = 1; stopId < numStops; stopId++) {
                graph.addUndirectedRoad(stopId, stopId + 1, roadId, 100 + roadId,
                        1 + random.nextInt(20), 1 + random.nextInt(100), false);
                roadId++;
            }

            for (int i = 0; i < numStops; i++) {
                int fromStop = random.nextInt(numStops) + 1;
                int toStop = random.nextInt(numStops) + 1;
                if (fromStop == toStop) {
                    toStop = (toStop % numStops) + 1;
                }
                graph.addUndirectedRoad(fromStop, toStop, roadId, 100 + roadId,
                        1 + random.nextInt(20), 1 + random.nextInt(100), false);
                roadId++;
            }

            new Dijkstra().findRoutes(graph, 1, Dijkstra.TRAVEL_TIME);

            long totalTime = 0;
            for (int run = 0; run < RUNS; run++) {
                long startTime = System.nanoTime();
                new Dijkstra().findRoutes(graph, 1, Dijkstra.TRAVEL_TIME);
                totalTime += System.nanoTime() - startTime;
            }

            double averageTime = totalTime / (double) RUNS / 1000000.0;
            System.out.println(numStops + "," + (roadId - 1) + "," + averageTime);
        }
    }
}

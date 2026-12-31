package structures;

import java.util.List;
import graph.Edge;
import graph.Graph;

public class Dijkstra {
    public static final int TRAVEL_TIME = 1;
    public static final int FARE = 2;

    public Result findRoutes(Graph graph, int startStop, int costType) {
        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null");
        }
        if (costType != TRAVEL_TIME && costType != FARE) {
            throw new IllegalArgumentException("Cost type must be travel time or fare");
        }

        int numStops = graph.getNumStops();
        if (startStop < 1 || startStop > numStops) {
            throw new IllegalArgumentException("Start stop is outside the graph range");
        }

        double[] distance = new double[numStops + 1];
        int[] previousStop = new int[numStops + 1];
        int[] previousBus = new int[numStops + 1];
        boolean[] visited = new boolean[numStops + 1];
        for (int stopId = 1; stopId <= numStops; stopId++) {
            distance[stopId] = Double.POSITIVE_INFINITY;
        }

        IndexedMinHeap heap = new IndexedMinHeap(numStops);
        distance[startStop] = 0;
        heap.insert(startStop, 0);

        while (!heap.isEmpty()) {
            int currentStop = heap.extractMin();
            if (visited[currentStop]) {
                continue;
            }
            visited[currentStop] = true;

            List<Edge> neighbors = graph.getNeighbors(currentStop);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge edge = neighbors.get(i);
                int nextStop = edge.getToStopId();
                if (edge.isClosed() || visited[nextStop]) {
                    continue;
                }

                double newDistance = distance[currentStop] + edge.getCost(costType);
                if (newDistance < distance[nextStop]) {
                    distance[nextStop] = newDistance;
                    previousStop[nextStop] = currentStop;
                    previousBus[nextStop] = edge.getBusNumber();

                    if (heap.contains(nextStop)) {
                        heap.decreaseKey(nextStop, newDistance);
                    } else {
                        heap.insert(nextStop, newDistance);
                    }
                }
            }
        }

        return new Result(graph, startStop, costType, distance, previousStop, previousBus);
    }

    public static class Result {
        private final Graph graph;
        private final int startStop;
        private final int costType;
        private final double[] distance;
        private final int[] previousStop;
        private final int[] previousBus;

        private Result(Graph graph, int startStop, int costType, double[] distance,
                int[] previousStop, int[] previousBus) {
            this.graph = graph;
            this.startStop = startStop;
            this.costType = costType;
            this.distance = distance;
            this.previousStop = previousStop;
            this.previousBus = previousBus;
        }

        public int getNumStops() {
            return distance.length - 1;
        }

        public boolean isReachable(int stopId) {
            checkStopId(stopId);
            return !Double.isInfinite(distance[stopId]);
        }

        public double getCostTo(int stopId) {
            checkStopId(stopId);
            return distance[stopId];
        }

        public void printRouteTo(int destinationStop) {
            checkStopId(destinationStop);
            if (!isReachable(destinationStop)) {
                System.out.println("No route is available to " + graph.getStopName(destinationStop));
                return;
            }

            int[] path = new int[distance.length];
            int pathLength = 0;
            int currentStop = destinationStop;
            while (currentStop != startStop) {
                path[pathLength] = currentStop;
                pathLength++;
                currentStop = previousStop[currentStop];
            }
            path[pathLength] = startStop;
            pathLength++;

            System.out.println("Route by "
                    + (costType == TRAVEL_TIME ? "travel time" : "fare") + ":");
            System.out.print(graph.getStopName(startStop));
            for (int i = pathLength - 2; i >= 0; i--) {
                int nextStop = path[i];
                System.out.print(" -- bus " + previousBus[nextStop] + " --> "
                        + graph.getStopName(nextStop));
            }
            System.out.println();
            System.out.println("Total "
                    + (costType == TRAVEL_TIME ? "travel time: " : "fare: ")
                    + distance[destinationStop]
                    + (costType == TRAVEL_TIME ? " minutes" : " rupees"));
        }

        private void checkStopId(int stopId) {
            if (stopId < 1 || stopId >= distance.length) {
                throw new IllegalArgumentException("Stop id is outside the result range");
            }
        }
    }
}

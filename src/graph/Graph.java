package graph;

import java.util.ArrayList;
import java.util.List;
import model.Stop;
import model.Road;
import rules.NetworkRules;

public class Graph {
    private final ArrayList<ArrayList<Edge>> adj;
    private final Stop[] stops;

    public Graph(int numStops) {
        if (numStops < 0) {
            throw new IllegalArgumentException("Number of stops cannot be negative");
        }

        stops = new Stop[numStops + 1];
        adj = new ArrayList<>(numStops + 1);
        for (int i = 0; i <= numStops; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public Graph(List<Stop> stopList) {
        this(getMaximumStopId(stopList));
        for (Stop stop : stopList) {
            if (stop.getStopId() < 1 || stop.getStopId() >= stops.length) {
                throw new IllegalArgumentException("Stop id is outside the graph range");
            }
            stops[stop.getStopId()] = stop;
        }
    }

    private static int getMaximumStopId(List<Stop> stopList) {
        if (stopList == null) {
            throw new IllegalArgumentException("Stop list cannot be null");
        }

        int maxId = 0;
        for (Stop stop : stopList) {
            if (stop.getStopId() > maxId) {
                maxId = stop.getStopId();
            }
        }
        return maxId;
    }

    public int getNumStops() {
        return adj.size() - 1;
    }

    public Stop getStop(int stopId) {
        checkStopId(stopId);
        return stops[stopId];
    }

    public String getStopName(int stopId) {
        checkStopId(stopId);
        if (stops[stopId] == null) {
            return "Stop " + stopId;
        }
        return stops[stopId].getStopName();
    }

    public List<Edge> getNeighbors(int stopId) {
        checkStopId(stopId);
        return adj.get(stopId);
    }

    public void addUndirectedRoad(int fromId, int toId, int roadId, int busNumber,
            double travelTime, double fare, boolean closed) {
        checkStopId(fromId);
        checkStopId(toId);
        adj.get(fromId).add(new Edge(toId, roadId, busNumber, travelTime, fare, closed));
        adj.get(toId).add(new Edge(fromId, roadId, busNumber, travelTime, fare, closed));
    }

    public void buildFromRoads(List<Road> roads, NetworkRules rules) {
        if (roads == null || rules == null) {
            throw new IllegalArgumentException("Roads and rules are required");
        }

        for (Road road : roads) {
            int roadId = road.getRoadId();
            boolean closed = rules.isRoadClosed(roadId);
            double travelTime = rules.getCongestionDelay(roadId, road.getTimeMin());
            addUndirectedRoad(road.getStopA(), road.getStopB(), roadId, road.getRouteNo(),
                    travelTime, road.getFareRs(), closed);
        }
    }

    private void checkStopId(int stopId) {
        if (stopId < 1 || stopId >= adj.size()) {
            throw new IllegalArgumentException("Stop id is outside the graph range");
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(4);
        graph.addUndirectedRoad(1, 2, 1, 101, 10, 25, false);
        graph.addUndirectedRoad(2, 3, 2, 102, 15, 30, false);
        graph.addUndirectedRoad(3, 4, 3, 103, 20, 35, true);

        for (int stopId = 1; stopId <= graph.getNumStops(); stopId++) {
            List<Edge> neighbors = graph.getNeighbors(stopId);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge edge = neighbors.get(i);
                System.out.println(stopId + " -> " + edge.getToStopId()
                        + " (time=" + edge.getTravelTime()
                        + ", fare=" + edge.getFare()
                        + ", bus=" + edge.getBusNumber()
                        + ", closed=" + edge.isClosed() + ")");
            }
        }
    }
}
